package model;

public class DeliveryStaff extends Staff {
    
    public DeliveryStaff() {}

    public DeliveryStaff(String name, String email, String password, Address address,
                         String phoneNumber, String birthDay,
                         String staffId, String position, String deliveryArea) {
        // Gọi constructor lớp cha (Staff)
        super(name, email, password, address, phoneNumber, birthDay, staffId, position);
    }

    

    @Override
    public String toString() {
        return "DeliveryStaff{" +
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
