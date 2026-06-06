package Controller;

import Session.Session;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class TransactionController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //model tabel/bentuk tabel/tabel virtual sblm diapply di view
    
    DefaultTableModel dtm = new DefaultTableModel();
    
    //KOnstruktor 
    public TransactionController() {
        Koneksi db = new Koneksi();
        db.config();
        this.stm = Koneksi.stm;
    }
    
    //Method 1 : Membuat model atau desain tabel virtual
    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID");
        this.dtm.addColumn("Date");
        this.dtm.addColumn("Time");
        this.dtm.addColumn("Employee's Name");
        this.dtm.addColumn("Customer's Name");
        this.dtm.addColumn("Quantity");
        this.dtm.addColumn("Method");
        this.dtm.addColumn("Total Price");
        return this.dtm;
    }
    
    //Method 2 : SELECT 
    public void tampilkanTransaction() {
        try {
            //persiapkan tabel virtual
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();
            
            //query
            this.sql = "SELECT * FROM transaction WHERE total_price IS NOT NULL";
            
            //jalankan
            this.res=this.stm.executeQuery(sql);
            
            //masukkan hasil querynya ke table virtual
            while(res.next()) {
                Object[] obj = new Object[8];
                //nama ahrus sama dengan yang di database
                obj[0] = res.getString("id_transaction");
                obj[1] = res.getString("date");
                obj[2] = res.getString("time");
                obj[3] = res.getString("employee_name");
                obj[4] = res.getString("customer_name");
                obj[5] = res.getString("total_qty");
                obj[6] = res.getString("method");
                obj[7] = res.getString("total_price");
                this.dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Query Failed" + e);
        }
    }
    
    public int getTotal() {
        int total = 0;
        try {
            this.sql = "SELECT SUM(total_qty) AS total FROM transaction";

            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                total = this.res.getInt("total"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotal: " + e.getMessage());
        }
        return total;
    }
    
    public DefaultTableModel createTableReceipt() {
        this.dtm.addColumn("Product");
        this.dtm.addColumn("Quantity");
        this.dtm.addColumn("Price");
        this.dtm.addColumn("Total Price");
        return this.dtm;
    }
    
    public void tampilkanStruk(int idTransaction) {
        try {
            // Hapus semua data yang ada di model tabel
            this.dtm.setRowCount(0); 

            //ambil struk dari id_transaction tertentu sj (pake where)
            this.sql = "SELECT title, qty, unit_price, subtotal FROM detail_transaction WHERE id_transaction = " + idTransaction;

            this.res = this.stm.executeQuery(sql);

            while (res.next()) {
                Object[] obj = new Object[4];
                obj[0] = res.getString("title");
                obj[1] = res.getInt("qty");
                obj[2] = res.getDouble("unit_price");
                obj[3] = res.getDouble("subtotal");
                this.dtm.addRow(obj);
            }
        } catch (Exception ex) {
            System.out.println("Query tampilkanStruk failed: " + ex);
        }
    }
    
    public int hitungTotalQty(int idTransaction) {
        int total = 0;
        try {
            this.sql = "SELECT SUM(qty) AS total FROM detail_transaction WHERE id_transaction = " + idTransaction;

            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                total = this.res.getInt("total"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotal: " + e.getMessage());
        }
        return total;
    }
    
    public int createNewTransaction() {
        int newId = -1;

        if (Koneksi.con == null) {
            new Koneksi().config();
        }

        // utk nilai awal biar ga error
        String employeeName = Session.getUsername();
        if (employeeName == null || employeeName.isEmpty()) {
            employeeName = "SYSTEM_ERROR";
        }

        String customerName = Session.getMember();
        if (customerName == null || customerName.isEmpty()) {
            customerName = "Customer";
        }

        String paymentMethod = Session.getMethod();
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            paymentMethod = "Cash";
        }

        // Nilai awal numerik: 0
        int totalQty = 0; 
        double totalPrice = 0.0; 

        String sql = "INSERT INTO transaction (date, time, employee_name, customer_name, method) "
                   + "VALUES (CURDATE(), CURTIME(), ?, ?, ?)";

        try (java.sql.PreparedStatement pst = Koneksi.con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, employeeName); 
            pst.setString(2, customerName);
            pst.setString(3, paymentMethod);

            pst.executeUpdate();

            try (ResultSet rs = pst.getGeneratedKeys()) {
                if (rs.next()) {
                    newId = rs.getInt(1); 
                }
            }
            System.out.println("Transaction success, new Transaction ID : #" + newId);
        } catch (Exception e) {
            System.err.println("Failed to make new Transaction ID. Error: " + e.getMessage()); 
            e.printStackTrace();
        }
        return newId;
    }
    
    public boolean updateTransaction(int id, double total, int totalQty, String empName, String custName, String method) {
        
        if (Koneksi.con == null) {
            new Koneksi().config();
        }
        
        String sqlUpdate = "UPDATE transaction SET "
                         + "employee_name = ?, "
                         + "customer_name = ?, "
                         + "total_qty = ?, "
                         + "method = ?, "
                         + "total_price = ? "
                         + "WHERE id_transaction = ?";
        
        try (java.sql.PreparedStatement pst = Koneksi.con.prepareStatement(sqlUpdate)) {
            pst.setString(1, empName);
            pst.setString(2, custName);
            pst.setInt(3, totalQty);
            pst.setString(4, method);
            pst.setDouble(5, total);
            pst.setInt(6, id);
            
            pst.executeUpdate();
            return true;
        } catch (Exception e) {
            System.err.println("Update transaction data failed. Error: " + e.getMessage());
            return false;
        }
    }
}
