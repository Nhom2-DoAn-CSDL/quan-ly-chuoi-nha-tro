package dao;

import MyCONN.MyConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Room;

public class RoomDAO {

    public List<Room> getByBranch(long branchId) {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT id, branch_id, room_type_id, room_code, floor_no, status "
                   + "FROM rooms WHERE branch_id = ? ORDER BY floor_no, room_code";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, branchId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Room(
                            rs.getLong("id"),
                            rs.getLong("branch_id"),
                            rs.getLong("room_type_id"),
                            rs.getString("room_code"),
                            rs.getInt("floor_no"),
                            rs.getString("status")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Room> getAvailableRooms(long branchId) {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT id, branch_id, room_type_id, room_code, floor_no, status "
                   + "FROM rooms WHERE branch_id = ? AND status = 'AVAILABLE' ORDER BY floor_no, room_code";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, branchId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Room(
                            rs.getLong("id"),
                            rs.getLong("branch_id"),
                            rs.getLong("room_type_id"),
                            rs.getString("room_code"),
                            rs.getInt("floor_no"),
                            rs.getString("status")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(Room r) {
        String sql = "INSERT INTO rooms (branch_id, room_type_id, room_code, floor_no, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, r.getBranchId());
            ps.setLong(2, r.getRoomTypeId());
            ps.setString(3, r.getRoomCode());
            ps.setInt(4, r.getFloorNo());
            ps.setString(5, r.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStatus(long roomId, String status) {
        String sql = "UPDATE rooms SET status = ? WHERE id = ?";

        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setLong(2, roomId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }public static void main(String[] args) {
        RoomDAO dao = new RoomDAO();
        List<Room> list = dao.getByBranch(1);
        System.out.println("Số phòng của cơ sở 1: " + list.size());
        for (Room r : list) {
            System.out.println(r.getRoomCode() + " - Tầng " + r.getFloorNo() + " - " + r.getStatus());
        }
    }
}