package model;

public class User {

    private String name;
    private String email;
    private String password;
    private Address address; // Thuộc lớp Address
    private String phoneNumber;
    private String birthDay;

    public User() {
    }

    public User(String name, String email, String password, Address address, String phoneNumber, String birthDay) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.birthDay = birthDay;
    }

    public User(String email, String name, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
    
        public User(String email, String name) {
        this.name = name;
        this.email = email;
      
    }

    // --- Getter & Setter ---
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }

    @Override
    public String toString() {
        return "User{"
                       + "name='" + name + '\''
                       + ", email='" + email + '\''
                       + ", address=" + (address != null ? address.toString() : "null")
                       + ", phoneNumber='" + phoneNumber + '\''
                       + ", birthDay='" + birthDay + '\''
                       + '}';
    }
}
