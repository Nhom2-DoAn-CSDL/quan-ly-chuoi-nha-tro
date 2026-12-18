package dao;

import MyCONN.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.StaffUser;
import model.Tenant;

public class AuthDAO {

    public StaffUser loginStaff(String username, String password) {
        String sql = "SELECT id, username, password_hash, full_name, phone, role, is_active "
                   + "FROM staff_users WHERE username = ? AND password_hash = ? AND is_active = 1";
        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    StaffUser s = new StaffUser();
                    s.setId(rs.getLong("id"));
                    s.setUsername(rs.getString("username"));
                    s.setPasswordHash(rs.getString("password_hash"));
                    s.setFullName(rs.getString("full_name"));
                    s.setPhone(rs.getString("phone"));
                    s.setRole(rs.getString("role"));
                    s.setActive(rs.getBoolean("is_active"));
                    return s;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Tenant loginTenant(String username, String password) {
        String sql = "SELECT id, citizen_id, username, password_hash, full_name, phone, is_portal_active "
                   + "FROM tenants WHERE username = ? AND password_hash = ? AND is_portal_active = 1";
        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Tenant t = new Tenant();
                    t.setId(rs.getLong("id"));
                    t.setCitizenId(rs.getString("citizen_id"));
                    t.setUsername(rs.getString("username"));
                    t.setPasswordHash(rs.getString("password_hash"));
                    t.setFullName(rs.getString("full_name"));
                    t.setPhone(rs.getString("phone"));
                    t.setPortalActive(rs.getBoolean("is_portal_active"));
                    return t;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}