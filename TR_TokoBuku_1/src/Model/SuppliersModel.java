package Model;

public class SuppliersModel {
    private int id;
    private String code;
    private String name;
    private String phone;
    private String product;
    private int quantity;
    private double price;
    private double total;
    
    public SuppliersModel() {
        
    }

    public SuppliersModel(int id, String code, String name, String phone, int quantity, double price, double total) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.quantity = quantity;
        this.price = price;
        this.total = quantity * price;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }
    
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
