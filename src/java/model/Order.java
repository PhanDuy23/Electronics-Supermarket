package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class Order {

    private String id;
    private Customer customer;               // Mối quan hệ 1-n: Mỗi đơn có 1 khách hàng
    private String status;                   // Trạng thái đơn hàng (online, offline, approved)
    private LocalDateTime time;              // Ngày giờ tạo đơn
    private List<OrderDetail> orderDetails;  // Danh sách chi tiết đơn hàng (1-n)
    private Float total;

    public Order() {
    }

    // ✅ Constructor đầy đủ
    public Order(String id, Customer customer, String status, LocalDateTime time, List<OrderDetail> orderDetails) {
        this.id = id;
        this.customer = customer;
        this.status = status;
        this.time = time;
        this.orderDetails = orderDetails;
    }

    // ✅ Constructor cơ bản (khi chưa cần danh sách chi tiết)
    public Order(String id, Customer customer, String status, LocalDateTime time) {
        this.id = id;
        this.customer = customer;
        this.status = status;
        this.time = time;
    }

    // --- Getter & Setter ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Float getTotal() {
        return total;
    }

    public void setTotal(Float total) {
        this.total = total;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTime() {
        if (time == null) {
            return "";
        }
       // chuyển Timestamp -> LocalDateTime
        DateTimeFormatter vietnamFormat
                       = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", new Locale("vi", "VN"));
        return time.format(vietnamFormat);
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public List<OrderDetail> getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(List<OrderDetail> orderDetails) {
        this.orderDetails = orderDetails;
    }

    @Override
    public String toString() {
        return "Order{"
                       + "id=" + id
                       + ", customer=" + (customer != null ? customer.getName() : "null")
                       + ", status='" + status + '\''
                       + ", time=" + time
                       + ", orderDetails=" + (orderDetails != null ? orderDetails.size() : 0)
                       + '}';
    }
}
