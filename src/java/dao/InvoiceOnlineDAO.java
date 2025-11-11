package dao;

import java.sql.*;

public class InvoiceOnlineDAO extends DAO {

    public boolean createInvoiceOnline(String order_id, String delivery_staff_id, String warehouse_staff_id) {
        String sql = "INSERT INTO InvoiceOnline (order_id, deliveryStaff_id, warehouseStaff_id) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order_id);
            ps.setString(2, delivery_staff_id);
            ps.setString(3, warehouse_staff_id);
            System.out.println("✅ Hóa đơn đã được thêm thành công!");
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("lỗi:"+ e);
            e.printStackTrace();
        }
        System.out.println("⚠️ Không thêm được hóa đơn.");
        return false;
    }
}
