package dao;

import model.DeliveryStaff;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryStaffDAO extends DAO{

    public List<DeliveryStaff> getDeliveryStaff() {
        List<DeliveryStaff> list = new ArrayList<>();

        String sql = "SELECT id, name, email, phoneNumber FROM DeliveryStaff";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                DeliveryStaff staff = new DeliveryStaff();
                staff.setId(rs.getString("id"));
                staff.setName(rs.getString("name"));
                staff.setEmail(rs.getString("email"));
                staff.setPhoneNumber(rs.getString("phoneNumber"));
                

                list.add(staff);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public DeliveryStaff getById(String id) {
        String sql = "SELECT * FROM DeliveryStaff WHERE id = ?";
        DeliveryStaff staff = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    staff = new DeliveryStaff();
                    staff.setId(rs.getString("id"));
                    staff.setName(rs.getString("name"));
                    staff.setEmail(rs.getString("email"));
                    staff.setPhoneNumber(rs.getString("phoneNumber"));
                    staff.setBirthDay(rs.getString("birthDay"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return staff;
    }
}
