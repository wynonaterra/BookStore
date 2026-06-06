package Controller;

import Model.ProductItem;
import Model.TransactionModel;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class DetailTransactionController {

    public Statement stm;
    public ResultSet res;
    public String sql;

    //model tabel/bentuk tabel/tabel virtual sebelum di apply di view
    DefaultTableModel dtm = new DefaultTableModel();

    //konstruktor
    public DetailTransactionController() {
        //objek koneksi
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }

    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID Detail Transaction");
        this.dtm.addColumn("Code");
        this.dtm.addColumn("Product Name");
        this.dtm.addColumn("Quantity");
        this.dtm.addColumn("Unit Price");
        this.dtm.addColumn("Sub Total");
        return this.dtm;
    }

    public void tampilkanProduct(int currentTransactionId) {
        try {
            //persiapkan tabel virtual
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();

            //query
            this.sql = "SELECT * FROM detail_transaction WHERE id_transaction = " + currentTransactionId;

            //jalankan
            this.res = this.stm.executeQuery(sql);

            //masukkan hasil querynya ke tabel virtul
            while (res.next()) {
                Object[] obj = new Object[6];
                //nama harus sama dengan yang di db
                obj[0] = res.getString("id_detail_transaction");
                obj[1] = res.getString("code");
                obj[2] = res.getString("title");
                obj[3] = res.getInt("qty");
                obj[4] = res.getDouble("unit_price");
                obj[5] = res.getDouble("subtotal");
                this.dtm.addRow(obj);
            }
        } catch (Exception ex) {
            System.out.println("Query failed " + ex);
        }
    }

    //ini untuk btnAdd nanti biar masukin code produk.
    public boolean inputProduct(int idTransaction, String a, int b) {
        TransactionModel produkDetail = this.ambilDataProduk(a);

        if (produkDetail.getProductName() == null || produkDetail.getUnitPrice() == 0.0) {
            System.out.println("Insert Failed: Product code " + a + " not found.");
            return false;
        }

        double unitPrice = produkDetail.getUnitPrice();
        double subTotal = unitPrice * b;

        ProductItem existing = findProduct(a);

        if (existing != null) {
            existing.setQty(existing.getQty() + b);  // update qty 
        } else {
            ProductItem item = new ProductItem(a, produkDetail.getProductName(), b, unitPrice);
            productList.add(item);
        }
        
        TransactionModel tm = new TransactionModel();
        tm.setCode(a);
        tm.setQty(b);
        tm.setProductName(produkDetail.getProductName());
        tm.setUnitPrice(unitPrice);
        tm.setSubTotal(subTotal);
        try {
            this.sql = "INSERT INTO detail_transaction (id_transaction, code, title, qty, unit_price, subtotal) "
                    + "VALUES (" + idTransaction + ","
                    + "'" + tm.getCode() + "', "
                    + "'" + tm.getProductName() + "', "
                    + tm.getQty() + ", "
                    + tm.getUnitPrice() + ", "
                    + tm.getSubTotal() + ")";

            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            System.out.println("Insert query failed detail: " + ex);
            return false;
        }
    }
    
    public boolean editProduct(int idDetail, String code, int qty) {
        // ambil data produk baru (nama dan harga) berdasarkan code yang baru
        TransactionModel produkDetail = this.ambilDataProduk(code); // Memanggil method ambilDataProduk

        if (produkDetail.getProductName() == null || produkDetail.getProductName().isEmpty()) {
            System.out.println("Update Failed: Product code " + code + " not found.");
            return false;
        }

        // hitung ulang subtotal
        double unitPrice = produkDetail.getUnitPrice();
        double subTotal = unitPrice * qty;
        String title = produkDetail.getProductName();

        try {
            this.sql = "UPDATE detail_transaction SET "
                     + "code='" + code + "', "
                     + "title='" + title + "', "
                     + "qty=" + qty + ", "
                     + "unit_price=" + unitPrice + ", "
                     + "subtotal=" + subTotal + " "
                     + "WHERE id_detail_transaction=" + idDetail; 

            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            System.out.println("Update query failed detail: " + ex);
            return false;
        }
    }

    public boolean deleteProduct(int idDetail) {
        try {
            this.sql = "DELETE FROM detail_transaction WHERE id_detail_transaction=" + idDetail;
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            System.out.println("" + ex);
            return false;
        }
    }

    //Method tampilkan namaProduk dan hargaSatuan
    public TransactionModel ambilDataProduk(String code) {
        // siapkan objek model untuk menampung hasil
        TransactionModel tm = new TransactionModel();
        tm.setCode(code);

        String sql = "SELECT title, price FROM product WHERE code = '" + code + "'";

        try {
            this.res = this.stm.executeQuery(sql);

            if (this.res.next()) {
                tm.setProductName(this.res.getString("title"));
                tm.setUnitPrice(this.res.getDouble("price"));
            } else {
                System.out.println("Produk dengan code " + code + " tidak ditemukan.");
            }
        } catch (Exception ex) {
            System.out.println("Failed getting product data: " + ex.getMessage());
        }

        return tm;
    }

    public double hitungSubtotal(String code, int qty) {
        double unitPrice = 0.0;
        double subTotal = 0.0;

        String sql = "SELECT price FROM product WHERE code = '" + code + "'";
        try {
            this.res = this.stm.executeQuery(sql);

            if (this.res.next()) {
                unitPrice = this.res.getDouble("price");
                subTotal = unitPrice * qty;
            } else {
                System.out.println("Product code " + code + " not found.");
            }
        } catch (Exception ex) {
            System.out.println("Failed calculating subtotal: " + ex.getMessage());
        }

        return subTotal;
    }
   
    public boolean deleteAllProducts(int currentTransactionId) {
        try {
            this.sql = "DELETE FROM detail_transaction WHERE id_transaction = " + currentTransactionId;
        
            int affectedRows = this.stm.executeUpdate(sql);
            return true;
        } catch (SQLException ex) {
            System.out.println("Failed DELETE query detail: " + ex.getMessage());
            return false;
        }
    }
    
    public DefaultTableModel getTableModel() {
        return this.dtm;
    }
    
    public ArrayList<ProductItem> productList = new ArrayList<>();
    
    public ProductItem findProduct(String code){
        for (ProductItem item : productList){
            if (item.getCode().equals(code)){
                return item;
            }
        }
        return null;
    }
    
    public void clearViewTable() {
        this.dtm.setRowCount(0); 
        this.dtm.fireTableDataChanged();
    }
    
    public boolean kurangiSemuaStok(int idTransaction) {
        BukuController bc = new BukuController();
        boolean success = true;

        String sqlSelect = "SELECT code, qty FROM detail_transaction WHERE id_transaction = " + idTransaction;

        try {
            ResultSet rs = this.stm.executeQuery(sqlSelect);
            
            while (rs.next()) {
                String code = rs.getString("code");
                int qty = rs.getInt("qty");
                
                boolean updateSuccess = bc.kurangiStok(code, qty);

                if (!updateSuccess) {
                    success = false; 
                    System.out.println("Failed reducing product stock: " + code);
                }
            }
            rs.close();
        } catch (java.sql.SQLException e) {
            System.out.println("Error while looping and reducing stock: " + e.getMessage());
            success = false;
        }
        
        return success;
    }
}
