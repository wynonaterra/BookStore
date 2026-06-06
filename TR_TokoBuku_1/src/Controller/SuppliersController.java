package Controller;

import Model.SuppliersModel;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class SuppliersController extends Abstract {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //model tabel/bentuk tabel/tabel virtual sblm diapply di view
    
    DefaultTableModel dtm = new DefaultTableModel();
    
    //KOnstruktor 
    public SuppliersController() {
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }
    
    //Method 1 : Membuat model atau desain tabel virtual
    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID");
        this.dtm.addColumn("Code");
        this.dtm.addColumn("Supplier");
        this.dtm.addColumn("Phone");
        this.dtm.addColumn("Product");
        this.dtm.addColumn("Quantity");
        this.dtm.addColumn("Price");
        this.dtm.addColumn("Total");
        return this.dtm;
        
    }
    
    //Method 2 : SELECT 
    @Override
    public void tampilkanSuppliers() {
        try {
            //persiapkan tabel virtual
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();
            
            //query
            this.sql = "SELECT * FROM suppliers";
            
            //jalankan
            this.res=this.stm.executeQuery(sql);
            
            //masukkan hasil querynya ke table virtual
            while(res.next()) {
                Object[] obj = new Object[8];
                //nama ahrus sama dengan yang di database
                obj[0] = res.getString("id");
                obj[1] = res.getString("code");
                obj[2] = res.getString("name");
                obj[3] = res.getString("phone");
                obj[4] = res.getString("product");
                obj[5] = res.getString("quantity");
                obj[6] = res.getString("price");
                obj[7] = res.getString("total");
                this.dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Query Failed" + e);
        }
    }
    
    //Method 3 : INSERT
    @Override
    public boolean tambahSuppliers(String a, String b, String c, String d, int e, double f) {
        //hubungkan dengan model
        SuppliersModel sup = new SuppliersModel();
        //set nilai ke model,
        sup.setCode(a);
        sup.setName(b);
        sup.setPhone(c);
        sup.setProduct(d);
        sup.setQuantity(e);
        sup.setPrice(f);
        
        double hitungTotal = sup.getQuantity() * sup.getPrice();
        sup.setTotal(hitungTotal);
        
        try {
            //query
            this.sql="INSERT INTO suppliers (code, name, phone, product, quantity, price, total) VALUES ('"+sup.getCode()+"','"+sup.getName()+"','"+sup.getPhone()+"','"+sup.getProduct()+"',"+sup.getQuantity()+","+sup.getPrice()+","+sup.getTotal()+")";
           
            //menjalankan query
            //untuk insert, update, delete, gunakan .exevuteUpdate(sql)
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
    
    @Override
    public boolean ubahSuppliers(int id, String code, String name, String phone, String product, int quantity, double price) {
        //hubungkan dengan model
        SuppliersModel sup = new SuppliersModel();
        
        //set ke model
        sup.setId(id);
        sup.setCode(code);
        sup.setName(name);
        sup.setPhone(phone);
        sup.setProduct(product);
        sup.setQuantity(quantity);
        sup.setPrice(price);
        
        double hitungTotal = sup.getQuantity() * sup.getPrice();
        sup.setTotal(hitungTotal);
        
        try {
            //query (petik tunggal '' untuk string, untuk double dan int tidak pakai petik apa-apa)
            // Controller.SuppliersController.java - Method 4: ubahSuppliers
            this.sql = "UPDATE suppliers SET " + "code='" + sup.getCode() + "', "+ "name='" + sup.getName() + "', "
                     + "phone='" + sup.getPhone() + "', " + "product='" + sup.getProduct() + "', " + "quantity=" + sup.getQuantity() + ", " 
                     + "price=" + sup.getPrice() + ", " + "total=" + sup.getTotal() + " "
                     + "WHERE id=" + sup.getId();

            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    //Method 5: DELETE
    @Override
    public boolean hapusSuppliers(int a) {
        //hubungkan dengan model
        SuppliersModel sup = new SuppliersModel();
        
        //set ke model
        sup.setId(a);
        
        try {
            this.sql="DELETE FROM suppliers WHERE id="+sup.getId()+"";
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public int getTotal() {
        int total = 0;
        try {
            this.sql = "SELECT SUM(quantity) AS total FROM suppliers";

            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                // Panggil nilai "totalQty" yang telah didefinisikan di SQL
                total = this.res.getInt("total"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotal: " + e.getMessage());
        }
        return total;
    }
}
