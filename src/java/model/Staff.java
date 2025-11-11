package model;

public class Staff extends User {
    private String id;
    private String position;

    public Staff() {}

    public Staff(String name, String email, String password, Address address,
                 String phoneNumber, String birthDay,
                 String staffId, String position) {
        // ✅ Gọi constructor của lớp cha (User)
        super(name, email, password, address, phoneNumber, birthDay);
        this.id = staffId;
        this.position = position;
    }
    public Staff(String staffId, String email,  String name, String position, String password) {
        // ✅ Gọi constructor của lớp cha (User)
        super(email, name, password);
        this.id = staffId;
        this.position = position;
    }

    // --- Getter & Setter ---
    public String getId() {
        return id;
    }

    public void setId(String staffId) {
        this.id = staffId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "staffId='" + id + '\'' +
                ", position='" + position + '\'' +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", birthDay='" + getBirthDay() + '\'' +
                ", address=" + (getAddress() != null ? getAddress().toString() : "null") +
                '}';
    }
}
