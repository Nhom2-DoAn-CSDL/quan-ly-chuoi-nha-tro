package dao;

import config.DBConnection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ui.contract.Models.RoomDTO;
import ui.contract.Models.RoomStatus;

/** Read projection for a trusted backend only. Apply branch scope before fetching tenant fields. */
public final class RoomDAO {
    public List<RoomDTO> read(boolean all, Set<Long> ids) throws SQLException {
        if (!all && ids.isEmpty()) return List.of();
        String scope = all ? "" : " WHERE r.branch_id IN (" +
                String.join(",", Collections.nCopies(ids.size(), "?")) + ")";
        String sql = """
                SELECT v.room_id,v.branch_id,v.branch_name,r.room_type_id,t.name AS type_name,
                       t.max_occupants,v.room_code,v.floor_no,v.room_status,rr.monthly_price,
                       v.contract_id,v.tenant_name,v.tenant_phone,v.agreed_rent,v.total_debt
                FROM dbo.v_RoomCurrentStatus v
                JOIN dbo.rooms r ON r.id=v.room_id AND r.branch_id=v.branch_id
                JOIN dbo.room_types t ON t.id=r.room_type_id
                LEFT JOIN dbo.room_rates rr ON rr.branch_id=r.branch_id AND rr.room_type_id=r.room_type_id
                    AND rr.valid_from<=CAST(GETDATE() AS date)
                    AND (rr.valid_to IS NULL OR rr.valid_to>CAST(GETDATE() AS date))
                """ + scope + " ORDER BY r.branch_id,r.room_code,r.id";
        var rows = new ArrayList<RoomDTO>();
        try (var c = DBConnection.getConnection(); var q = c.prepareStatement(sql)) {
            int index = 1;
            if (!all) for (long id : ids) q.setLong(index++, id);
            try (var r = q.executeQuery()) {
                while (r.next()) {
                    long branch = r.getLong("branch_id");
                    if (!all && !ids.contains(branch)) throw new SQLException("Unexpected branch");
                    rows.add(new RoomDTO(r.getLong("room_id"), branch, r.getString("branch_name"),
                            r.getLong("room_type_id"), r.getString("type_name"), r.getInt("max_occupants"),
                            r.getString("room_code"), r.getInt("floor_no"),
                            RoomStatus.valueOf(r.getString("room_status")), r.getBigDecimal("monthly_price"),
                            r.getObject("contract_id", Long.class), r.getString("tenant_name"),
                            r.getString("tenant_phone"), r.getBigDecimal("agreed_rent"), r.getBigDecimal("total_debt")));
                }
            }
        }
        return List.copyOf(rows);
    }
}
