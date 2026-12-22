package service;

import dao.RoomDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.Set;
import ui.contract.Models.Role;
import ui.contract.Models.RoomDTO;
import ui.contract.ServiceException;
import ui.contract.SessionContext;

public final class RoomService {
    private final BranchService.Authority authority;
    private final RoomDAO dao = new RoomDAO();

    public RoomService(BranchService.Authority authority) {
        this.authority = java.util.Objects.requireNonNull(authority);
    }

    public List<RoomDTO> getRooms(SessionContext session, Long branchId) throws ServiceException {
        var grant = BranchService.requireEmployee(authority, session);
        boolean admin = grant.role() == Role.ADMIN;
        if (branchId != null && (branchId <= 0 || (!admin && !grant.branches().contains(branchId))))
            throw new ServiceException(229, "Không có quyền xem cơ sở này.");
        Set<Long> ids = branchId == null ? grant.branches() : Set.of(branchId);
        if (!admin && ids.isEmpty()) return List.of();
        try {
            return dao.read(admin && branchId == null, ids);
        } catch (SQLException | IllegalArgumentException ex) {
            throw new ServiceException(ex instanceof SQLException sql ? sql.getErrorCode() : 0,
                    "Không thể tải danh sách phòng.");
        }
    }
}
