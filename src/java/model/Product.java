package model;

public class Product {

    private String id;
    private String name;
    private String manufacturer;
    private int quantity;
    private double price;
    private String description;
    private String img;
    private String status;

    // Constructor rỗng
    public Product() {
    }

    // Constructor đầy đủ
    public Product(String id, String name, String manufacturer, int quantity, double price,
                   String description, String img, String status) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.quantity = quantity;
        this.price = price;
        this.description = description;
        this.img = img;
        this.status = status;
    }

    public Product(String id, String name,  double price, String img ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.img = img;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPrice() {
        return String.format("%,.0f", price);
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
