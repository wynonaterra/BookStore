package Controller;

import Model.AccountModelCoba;
import java.sql.Statement;
import java.sql.ResultSet;

public class AccountController {
    public Statement stm;
    public ResultSet res;
    public String sql;
    
    public AccountController(){
        Koneksi db = new Koneksi();
        db.config();
        this.stm = db.stm;
    }

    public boolean cekLogin(String un, String pw, String role) {
        AccountModelCoba amc = new AccountModelCoba();
        amc.setUsername(un);
        amc.setPassword(pw);
        amc.setRole(role);
        boolean status = false;

        //query ke database + cek 
        try {
            this.sql = "SELECT * FROM account WHERE username='" + amc.getUsername() + "'AND password='" + amc.getPassword() + "'AND role='" + amc.getRole() + "'";

            //menjalankan query
            //khusus SELECT gunakan 'executeQuery'
            this.res = this.stm.executeQuery(sql);

            //pengecekan
            if (res.next()) {
                status = true;
            } else {
                status = false;
            }
        } catch (Exception ex) {
            System.out.println("Query failed!");
        }
        return status;
    }
}
