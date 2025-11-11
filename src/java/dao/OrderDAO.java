/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Address;
import model.Customer;
import model.Order;
import model.OrderDetail;
import model.Product;

/**
 *
 * @author FPT
 */
public class OrderDAO extends DAO {

    public List<Order> getOrdersByStatus(String status, int limit, int offset) {
        List<Order> orders = new ArrayList<>();

        String sql = """
        SELECT 
            o.id AS o_id, o.status AS o_status, o.time AS o_time,
            c.id AS c_id, c.name AS c_name, c.email AS c_email, 
            c.phoneNumber AS c_phone, c.birthDay AS c_birth,
            a.id AS a_id, a.province AS a_province, a.ward AS a_ward, a.detail AS a_detail
        FROM `Order` o
        JOIN Customer c ON o.customer_id = c.id
        JOIN Address a ON c.address_id = a.id
        WHERE o.status LIKE ?
        ORDER BY o.id DESC
        LIMIT ? OFFSET ?
        """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status + "%"); // hoặc chỉ status nếu không cần LIKE pattern
            ps.setInt(2, limit);
            ps.setInt(3, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Customer customer = new Customer();
                    customer.setId(rs.getString("c_id"));
                    customer.setName(rs.getString("c_name"));
                    customer.setEmail(rs.getString("c_email"));
                    customer.setPhoneNumber(rs.getString("c_phone"));
                    customer.setBirthDay(rs.getString("c_birth"));

                    Address address = new Address(
                                   rs.getString("a_province"),
                                   rs.getString("a_ward"),
                                   rs.getString("a_detail")
                    );
                    customer.setAddress(address);

                    List<OrderDetail> orderDetails = getOrderDetailsByOrderId(rs.getString("o_id"));

                    Order order = new Order(
                                   rs.getString("o_id"),
                                   customer,
                                   rs.getString("o_status"),
                                   rs.getTimestamp("o_time").toLocalDateTime(),
                                   orderDetails
                    );

                    orders.add(order);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    private List<OrderDetail> getOrderDetailsByOrderId(String orderId) throws SQLException {
        List<OrderDetail> details = new ArrayList<>();

        String sql = """
                SELECT 
                    od.id AS od_id, od.quantity, od.price,
                    p.id AS p_id, p.name AS p_name, p.img AS p_img, p.price AS p_price
                FROM OrderDetail od
                JOIN Product p ON od.product_id = p.id
                WHERE od.order_id = ?
                """;

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getString("p_id"));
                    product.setName(rs.getString("p_name"));
                    product.setImg(rs.getString("p_img"));
                    product.setPrice(rs.getDouble("p_price"));

                    OrderDetail detail = new OrderDetail();
                    detail.setId(rs.getString("od_id"));
                    detail.setProduct(product);
                    detail.setQuantity(rs.getInt("quantity"));
                    detail.setPrice(rs.getFloat("price"));

                    details.add(detail);
                }
            }
        }

        return details;
    }

    public boolean updateOrderStatus(String orderId, String status) {
        String sql = "UPDATE `Order` SET status = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, orderId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // true nếu có ít nhất 1 dòng được cập nhật

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getTotalOrder(String status) {
        String sql = "SELECT COUNT(*) AS total FROM `order` WHERE status = ?";
        int total = 0;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }

   
}
