package Controller;

import Model.BukuModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class BukuController {
    public Connection con;
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    DefaultTableModel dtm = new DefaultTableModel();
    
    //konstruktor
    public BukuController() {
        //objek koneksi
        Koneksi db = new Koneksi();
        db.config();
        
        this.con = db.con;
        this.stm = db.stm;
        
        dtm = new DefaultTableModel();
        dtm.addColumn("ID");
        dtm.addColumn("Kode");
        dtm.addColumn("Judul");
        dtm.addColumn("Penulis");
        dtm.addColumn("Stock");
        dtm.addColumn("Harga");
    }
    
    public DefaultTableModel getTableModel(){
        return dtm;
    }
    
    public DefaultTableModel getModelBuku(){
        return this.dtm;
    }
    
    //method : SELECT
    public void tampilkanBuku(){
        try {
            dtm.setRowCount(0);
            
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();
            
            sql = "SELECT * FROM product";
            res = this.stm.executeQuery(sql);
            
            while(res.next()){
                Object[] obj = new Object[6];
                
                obj[0] = res.getString("ID");
                obj[1] = res.getString("code");
                obj[2] = res.getString("title");
                obj[3] = res.getString("writer");
                obj[4] = res.getString("stock");
                obj[5] = res.getString("price");
                this.dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Gagal query: "+e);
        }
    }
    
    //method: INSERT
    public boolean tambahBuku(String b,String c,String d,int e,double f){
        BukuModel bm = new BukuModel();
        bm.setCode(b);
        bm.setTitle(c);
        bm.setWriter(d);
        bm.setStock(e);
        bm.setPrice(f);
        
        try {
            this.sql="INSERT INTO product (code,title,writer,stock,price) VALUES ("
                    + "'"+bm.getCode()+"',"
                    + "'"+bm.getTitle()+"',"
                    + "'"+bm.getWriter()+"',"
                    + ""+bm.getStock()+","
                    + ""+bm.getPrice()+""
                    + ")";
            
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            ex.getMessage();
            return false;
        }
    }
    
    //method: UPDATE
    public boolean ubahDataBuku(int a,String b,String c,String d,int e,double f){
        BukuModel bm = new BukuModel();
        bm.setId(a);
        bm.setCode(b);
        bm.setTitle(c);
        bm.setWriter(d);
        bm.setStock(e);
        bm.setPrice(f);
        
        try {
            this.sql="UPDATE product SET "
                    + "code='"+bm.getCode()+"',"
                    + "title='"+bm.getTitle()+"',"
                    + "writer='"+bm.getWriter()+"',"
                    + "stock="+bm.getStock()+","
                    + "price="+bm.getPrice()+" "
                    + " WHERE ID="+bm.getId()+"";
                    
                    this.stm.executeUpdate(sql);
                    return true;
        } catch (Exception ex) {
            return false;
        }
    }
    
    //method: DELETE
    public boolean hapusDataBuku(int a){
        BukuModel bm = new BukuModel();
        bm.setId(a);
        
        try {
            this.sql = "DELETE FROM buku WHERE ID=" + a;
            this.stm.executeUpdate(sql);
            return true; 
        } catch (Exception ex) {
            System.out.println("Deletion Failed: " + ex.getMessage());
            return false; 
        }
    }
    
    public int getTotal() {
        int total = 0;
        try {
            //sum, jumlahin banyak stock dari tiap produk
            this.sql = "SELECT SUM(stock) AS total FROM product";

            // ambil dari query trs hasil disimpenpake result set
            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                total = this.res.getInt("total"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotal: " + e.getMessage());
        }
        return total;
    } 
    
    //ngurangi stock produk sesuai codenya nanti dipanggil di dtc
    public boolean kurangiStok(String code, int qty) {
        String sql = "UPDATE product SET stock = stock - " + qty + " WHERE code = '" + code + "'";

        try {
            if (this.stm == null) {
                Koneksi db = new Koneksi();
                db.config();
                this.stm = db.stm;
            }
            
            this.stm.executeUpdate(sql);
            return true;
        } catch (java.sql.SQLException ex) {
            System.out.println("Failed to reduce stock for product " + code + ": " + ex.getMessage());
            return false;
        }
    }
}

