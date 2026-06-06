package Controller;

import Model.EmployeeModel;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class EmployeeController {

    public Statement stm;
    public ResultSet res;
    public String sql;

    //model tabel/bentuk tabel/tabel virtual sebelum di apply di view
    DefaultTableModel dtm = new DefaultTableModel();

    //konstruktor
    public EmployeeController() {
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }

    //Method 1: membuat model atau desain tabel virtual
    public DefaultTableModel createTable() {
        this.dtm.addColumn("ID Employee");
        this.dtm.addColumn("Username");
        this.dtm.addColumn("Password");
        this.dtm.addColumn("Name");
        this.dtm.addColumn("Phone");
        return this.dtm;
    }

    //Method 2: SELECT
    public void tampilkanEmployee() {
        try {
            //persiapkan tabel virtual
            this.dtm.getDataVector().removeAllElements();
            this.dtm.fireTableDataChanged();

            //query
            this.sql = "SELECT * FROM employee";

            //jalankan
            this.res = this.stm.executeQuery(sql);

            //masukkan hasil querynya ke tabel virtul
            while (res.next()) {
                Object[] obj = new Object[5];
                //nama harus sama dengan yang di db
                obj[0] = res.getString("id");
                obj[1] = res.getString("username");
                obj[2] = res.getString("password");
                obj[3] = res.getString("name");
                obj[4] = res.getString("phone");
                this.dtm.addRow(obj);
            }
        } catch (Exception ex) {
            System.out.println("Gagal query " + ex);
        }
    }

    //Method 3: INSERT
    public boolean tambahEmployee(String a, String b, String c, String d) {
        //hubungkan dengan model
        EmployeeModel em = new EmployeeModel();
        //set nilai ke model
        em.setUsername(a);
        em.setPassword(b);
        em.setName(c);
        em.setPhone(d);

        try {
            //query
            this.sql = "INSERT INTO employee(username,password,name,phone) VALUES ('" + em.getUsername() + "','" + em.getPassword() + "','" + em.getName() + "','" + em.getPhone() + "')";
            
            //menjalankan query
            //untuk insert, update, delete gunakan .executeUpdate(sql)
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    //Method 4: UPDATE
    public boolean ubahEmployee(int a, String b, String c, String d, String e) {
        //hubungkan dengan model
        EmployeeModel em = new EmployeeModel();
        //set ke model
        em.setId(a);
        em.setUsername(b);
        em.setPassword(c);
        em.setName(d);
        em.setPhone(e);

        try {
            this.sql = "UPDATE employee SET username='" + em.getUsername() + "', password='" + em.getPassword() + "', name='" + em.getName() + "', phone='" + em.getPhone() + "' WHERE id=" + em.getId() + "";

            //menjalankan query
            //untuk insert, update, delete gunakan .executeUpdate(sql)
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    //Method 5: DELETE
    public boolean hapusEmployee(int a, String b, String c, String d, String e) {
        //hubungkan dengan model
        EmployeeModel em = new EmployeeModel();
        //set model
        em.setId(a);
        em.setUsername(b);
        em.setPassword(c);
        em.setName(d);
        em.setPhone(e);

        try {
            this.sql = "DELETE FROM employee WHERE id=" + em.getId() + "";
            this.stm.executeUpdate(sql);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
    
    public int getTotal() { // Ubah nama method agar lebih jelas
        int total = 0;
        try {
            // Gunakan COUNT(*) untuk menghitung semua baris, dan beri alias "totalData"
            this.sql = "SELECT COUNT(*) AS totalData FROM employee"; 

            this.res = this.stm.executeQuery(sql); 

            if (this.res.next()) {
                total = this.res.getInt("totalData"); 
            }

        } catch (Exception e) {
            System.out.println("Error getTotalCustomers: " + e.getMessage());
        }
        return total;
    }
}
