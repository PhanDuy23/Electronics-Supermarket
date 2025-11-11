package model;

public class Customer extends User {
    private String id;

    public Customer() {}

    public Customer(String id, String name, String email, String password, Address address,
                 String phoneNumber, String birthDay,
                  String position) {
        // ✅ Gọi constructor của lớp cha (User)
        super(name, email, password, address, phoneNumber, birthDay);
        this.id = id;
    }
    public Customer (String id, String email, String name) {
        // ✅ Gọi constructor của lớp cha (User)
        super(email, name);
        this.id = id;
    }

    // --- Getter & Setter ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

}
