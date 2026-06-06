package Controller;

import Model.CustomerModel;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class CustomerController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    //model tabel/bentuk tabel/tabel virtual sblm diapply di view
    
    DefaultTableModel dtm = new DefaultTableModel();
    
    //KOnstruktor 
    public CustomerController() {
        Koneksi db = new Koneksi();
        db.config();
        this.stm = Koneksi.stm;
    }
    
    //Method 1 : Membuat model atau desain tabel virtual
    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID");
        this.dtm.addColumn("Username");
        this.dtm.addColumn("Name");
        this.dtm.addColumn("Phone");
        return this.dtm;
    }
    
    //Method 2 : SELECT 
    public void tampilkanCustomer() {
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
                obj[1] = res.getString("username");
                obj[2] = res.getString("name");
                obj[3] = res.getString("phone");
                this.dtm.addRow(obj);
            }
        } catch (Exception e) {
            System.out.println("Gagal Query " + e);
        }
    }
    
    public int getTotal() {
        int total = 0;
        try {
            //count, hitung ada brp baris dari customer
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
    
    //ambil kolom username
    public String[] getAllUsernames() {
        int total = this.getTotal(); 
        if (total == 0) {
            return new String[]{};
        }

        String[] usernames = new String[total];

        try {
            this.sql = "SELECT username FROM customer ORDER BY username ASC";
            this.res = this.stm.executeQuery(sql);

            int i = 0;
            while (res.next()) {
                usernames[i] = res.getString("username");
                i++;
            }
        } catch (SQLException e) {
            System.err.println("Error getting username: " + e.getMessage());
            return new String[]{}; 
        }
        return usernames;
    }

    //pakai CustomerModel untuk nanti return semua data customer (yg variabel e ada di model) klo diketahui usernamenya
    public CustomerModel getCustomerByUsername(String username) {
        CustomerModel cm = new CustomerModel();
        this.sql = "SELECT id, name, phone FROM customer WHERE username = '" + username + "'";

        try {
            this.res = this.stm.executeQuery(sql);
            if (res.next()) {
                cm.setId(res.getInt("id"));
                cm.setUsername(username);
                cm.setName(res.getString("name"));
                cm.setPhone(res.getString("phone"));
                return cm;
            }
        } catch (SQLException e) {
            System.err.println("Error getCustomerByUsername: " + e.getMessage());
        }
        return null; 
    }
    
}
