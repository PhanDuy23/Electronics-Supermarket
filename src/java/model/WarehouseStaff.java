package model;

public class WarehouseStaff extends Staff {

    public WarehouseStaff() {}

    public WarehouseStaff(String name, String email, String password, Address address,
                          String phoneNumber, String birthDay,
                          String staffId, String position, String warehouseName) {
        super(name, email, password, address, phoneNumber, birthDay, staffId, position);
    }
  

    @Override
    public String toString() {
        return "WarehouseStaff{" +
                "staffId='" + getId() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", phoneNumber='" + getPhoneNumber() + '\'' +
                ", birthDay='" + getBirthDay() + '\'' +
                ", address=" + (getAddress() != null ? getAddress().toString() : "null") +
                '}';
    }
}
