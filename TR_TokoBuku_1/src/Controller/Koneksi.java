package Controller;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;

//class ini berguna untuk membangun koneksi dengan database
public class Koneksi {
    public static Connection con; //untuk koneksi
    public static Statement stm; //untuk perintah
    
    //method untuk konfigurasi
    public void config() {
        try {
            //variabel2 untuk koneksi. untuk masuk ke mysql
            String url = "jdbc:mysql://localhost/db_tokobuku";
            String user = "root";
            String pass = "";
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            //menggabungkan variabel tsb menjadi String Connection
            con = DriverManager.getConnection(url, user, pass);
            
            //membuat sql statement
            stm = (Statement)con.createStatement();
            System.out.println("Koneksi Berhasil...");
        } catch (Exception e) {
            System.out.println("Koneksi Gagal...");
        }
    }
}
