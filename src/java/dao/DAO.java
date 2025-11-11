package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAO {

    // 🔹 Cấu hình thông tin MySQL của bạn
    private static final String URL = "jdbc:mysql://localhost:3306/supermarket";
    private static final String USER = "root";      // tên đăng nhập MySQL
    private static final String PASSWORD = "123456";      // mật khẩu (để trống nếu bạn chưa đặt)

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Nạp driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Tạo kết nối
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Kết nối MySQL thành công!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy Driver MySQL!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Lỗi khi kết nối MySQL!");
            e.printStackTrace();
        }
        return conn;
    }

}
