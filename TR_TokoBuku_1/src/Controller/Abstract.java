package Controller;

/**
 *
 * @author Lenovo
 */
abstract class Abstract {
    
    
    //METHOD UNTUK CUSTOMER
//    abstract void tampilkanEmployee();
    
    //METHOD UNTUK EMPLOYEES
//    abstract void tampilkanEmployee();
//    abstract boolean tambahEmployee(String a, String b, String c, String d);
//    abstract boolean ubahEmployee(int a, String b, String c, String d, String e);
//    abstract boolean hapusEmployee(int a);
       
    //METHOD UNTUK SUPPLIERS
    abstract void tampilkanSuppliers();
    abstract boolean tambahSuppliers(String a, String b, String c, String d, int e, double f);
    abstract boolean ubahSuppliers(int id, String code, String name, String phone, String product, int quantity, double price);
    abstract boolean hapusSuppliers(int a);
    abstract int getTotal();
}
