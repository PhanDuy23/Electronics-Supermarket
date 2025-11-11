package model;

public class Address {
    private String id;
    private String province;
    private String ward;
    private String detail;

    public Address() {}

    public Address(String id, String province, String ward, String detail) {
        this.id = id;
        this.province = province;
        this.ward = ward;
        this.detail = detail;
    }
     public Address(String province, String ward, String detail) {
        this.province = province;
        this.ward = ward;
        this.detail = detail;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    @Override
    public String toString() {
        return detail + ", " + ward + ", " + province;
    }
}
