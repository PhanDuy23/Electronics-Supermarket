package model;

import java.time.LocalDateTime;
import java.util.Date;

public class InvoiceOnline extends Order {

    private WarehouseStaff warehouseStaff;   // nhân viên kho
    private DeliveryStaff deliveryStaff;     // nhân viên giao hàng
    private LocalDateTime approveTime;       // thời gian duyệt đơn

    // ✅ Constructor mặc định
    public InvoiceOnline() {
        super();
    }

    // ✅ Constructor đầy đủ kế thừa từ Order
    public InvoiceOnline( WarehouseStaff warehouseStaff, DeliveryStaff deliveryStaff) {
        this.warehouseStaff = warehouseStaff;
        this.deliveryStaff = deliveryStaff;

    }

    // ✅ Getter & Setter
    public WarehouseStaff getWarehouseStaff() {
        return warehouseStaff;
    }

    public void setWarehouseStaff(WarehouseStaff warehouseStaff) {
        this.warehouseStaff = warehouseStaff;
    }

    public DeliveryStaff getDeliveryStaff() {
        return deliveryStaff;
    }

    public void setDeliveryStaff(DeliveryStaff deliveryStaff) {
        this.deliveryStaff = deliveryStaff;
    }

    public LocalDateTime getApproveTime() {
        return approveTime;
    }

    public void setApproveTime(LocalDateTime approveTime) {
        this.approveTime = approveTime;
    }

    // ✅ Ghi đè phương thức toString() (hữu ích khi debug)
    @Override
    public String toString() {
        return "InvoiceOnline{" +
                "id='" + getId() + '\'' +
                ", customer=" + (getCustomer() != null ? getCustomer().getName() : "null") +
                ", status='" + getStatus() + '\'' +
                ", warehouseStaff=" + (warehouseStaff != null ? warehouseStaff.getName() : "null") +
                ", deliveryStaff=" + (deliveryStaff != null ? deliveryStaff.getName() : "null") +
                ", approveTime=" + approveTime +
                '}';
    }
}
