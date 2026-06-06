package Controller;

import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class ReceiptController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //model tabel/bentuk tabel/tabel virtual sblm diapply di view
    
    DefaultTableModel dtm = new DefaultTableModel();
    
    //KOnstruktor 
    public ReceiptController() {
        Koneksi db = new Koneksi();
        db.config();
        this.stm = Koneksi.stm;
    }
    
    //Method 1 : Membuat model atau desain tabel virtual
    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID");
        this.dtm.addColumn("Name");
        this.dtm.addColumn("Phone");
        this.dtm.addColumn("Username");
        return this.dtm;
    }
    
    //Method 2 : SELECT 
    public void tampilkanReceipt() {
        try {
            //persiapkan tabel virtual
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();
            
            //query
            this.sql = "SELECT * FROM customer";
            
            //jalankan
            this.res=this.stm.executeQuery(sql);
            
            //masukkan hasil querynya ke table virtual
            while(res.next()) {
                Object[] obj = new Object[4];
                //nama ahrus sama dengan yang di database
                obj[0] = res.getString("id");
                obj[1] = res.getString("name");
                obj[2] = res.getString("phone");
                obj[3] = res.getString("username");
                this.dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Query Failed" + e);
        }
    }
    
    public int getTotal() {
        int total = 0;
        try {
            this.sql = "SELECT COUNT(*) AS totalData FROM customer"; 

            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                total = this.res.getInt("totalData"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotal: " + e.getMessage());
        }
        return total;
    }
}
