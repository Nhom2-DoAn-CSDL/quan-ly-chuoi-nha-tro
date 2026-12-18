package dao;

import MyCONN.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Branch;

public class BranchDAO {

    public List<Branch> getAll() {
        List<Branch> list = new ArrayList<>();
        String sql = "SELECT id, code, name, address, phone, is_active FROM branches ORDER BY id";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Branch(
                        rs.getLong("id"),
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        rs.getBoolean("is_active")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Branch b) {
        String sql = "INSERT INTO branches (code, name, address, phone, is_active) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getCode());
            ps.setString(2, b.getName());
            ps.setString(3, b.getAddress());
            ps.setString(4, b.getPhone());
            ps.setBoolean(5, b.isActive());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Branch b) {
        String sql = "UPDATE branches SET name = ?, address = ?, phone = ?, is_active = ? WHERE id = ?";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getName());
            ps.setString(2, b.getAddress());
            ps.setString(3, b.getPhone());
            ps.setBoolean(4, b.isActive());
            ps.setLong(5, b.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Tạm ngừng hoạt động (không xóa vật lý)
    public boolean setActive(long id, boolean isActive) {
        String sql = "UPDATE branches SET is_active = ? WHERE id = ?";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, isActive);
            ps.setLong(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static void main(String[] args) {
        BranchDAO dao = new BranchDAO();
        List<Branch> list = dao.getAll();
        System.out.println("Số lượng cơ sở lấy được: " + list.size());
        for (Branch b : list) {
            System.out.println(b.toString());
        }
    }
}