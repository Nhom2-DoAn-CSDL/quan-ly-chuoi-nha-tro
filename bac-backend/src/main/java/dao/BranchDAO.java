package dao;

import config.DBConnection;
import model.Branch;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BranchDAO {
    public List<Branch> getBranches() throws SQLException {
        return findAll();
    }

    public List<Branch> findAll() throws SQLException {
        String sql = "SELECT id, code, name, address, phone, is_active FROM dbo.branches ORDER BY code";
        List<Branch> branches = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                Branch branch = new Branch();
                branch.setId(rows.getLong("id"));
                branch.setCode(rows.getString("code"));
                branch.setName(rows.getString("name"));
                branch.setAddress(rows.getString("address"));
                branch.setPhone(rows.getString("phone"));
                branch.setIsActive(rows.getBoolean("is_active"));
                branches.add(branch);
            }
        }
        return branches;
    }
}