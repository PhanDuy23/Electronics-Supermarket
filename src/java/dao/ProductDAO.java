package dao;

import java.sql.*;
import java.util.*;
import model.Product;

public class ProductDAO extends DAO {

    public List<Product> searchProducts(String query, int offset, int limit) {
        List<Product> list = new ArrayList<>();
        System.out.println("query:" + query);
        query = query.trim();
        if (query == null || query.trim().isEmpty()) {
            return list;
        }

        String sql = "SELECT id, name, price, img "
                       + "FROM product "
                       + "WHERE id like ? OR name LIKE ? "
                       + "LIMIT ? OFFSET ?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + query + "%");
            ps.setString(2, "%" + query + "%");
            ps.setInt(3, limit);   // số lượng bản ghi mỗi trang
            ps.setInt(4, offset);  // vị trí bắt đầu (offset = (page - 1) * limit)

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("id");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    String img = rs.getString("img");
                    list.add(new Product(id, name, price, img));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Product getProductById(String productId) {
        Product product = null;

        String sql = "SELECT id, name, manufacturer, quantity, price, description, img, status "
                       + "FROM product WHERE id = ?";

        try (Connection conn = DAO.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    product = new Product(
                                   rs.getString("id"),
                                   rs.getString("name"),
                                   rs.getString("manufacturer"),
                                   rs.getInt("quantity"),
                                   rs.getDouble("price"),
                                   rs.getString("description"),
                                   rs.getString("img"),
                                   rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

    public int getTotalProductByKeyword(String keyword) {
        String sql = "SELECT COUNT(*) AS total FROM `product` WHERE id LIKE ? OR name LIKE ?";
        int total = 0;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }

    public boolean updateProductStockAfterOrder(String orderId) {
        String sql = """
        UPDATE product p
        JOIN orderdetail od ON p.id = od.product_id
        SET p.quantity = p.quantity - od.quantity
        WHERE od.order_id = ?
    """;

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, orderId);
            int rowsAffected = ps.executeUpdate();

            System.out.println("✅ Đã cập nhật tồn kho cho " + rowsAffected + " sản phẩm trong đơn " + orderId);
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

}
