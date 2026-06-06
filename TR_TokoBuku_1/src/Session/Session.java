package Session;

public class Session {
    //semua static karena agar bisa diakses oleh seluruh objek 
    private static String username;
    private static String role;
    private static String member;
    private static String method;
    private static double totalPrice;

    public static void setSession(String uname, String r) {
        username = uname;
        role = r;
    }
    
    public static void setSessionMember(String unameCust){
        member = unameCust;
    }
    
    public static void setSessionMethod(String meth){
        method = meth;
    }

    public static String getMethod() {
        return method;
    }

    public static void setMethod(String method) {
        Session.method = method;
    }
    
    public static String getMember() {
        return member;
    }

    public static void setMember(String member) {
        Session.member = member;
    }

    public static Double getTotalPrice() {
        return totalPrice;
    }

    public static void setPrice(Double price) {
        Session.totalPrice = price;
    }
    
    public static String getUsername() {
        return username;
    }

    public static void setUsername(String username) {
        Session.username = username;
    }

    public static String getRole() {
        return role;
    }

    public static void setRole(String role) {
        Session.role = role;
    }
    
    
}