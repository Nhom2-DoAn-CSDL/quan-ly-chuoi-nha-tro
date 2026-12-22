package service;

import dao.BranchDAO;
import ui.contract.Models.BranchDTO;
import ui.contract.Models.Role;
import ui.contract.SessionContext;
import ui.contract.ServiceException;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Read-only delegate for BackendGateway.getBranches. No mock login fallback. */
public final class BranchService {
    public record Grant(long userId, Role role, Set<Long> branches) {
        public Grant { branches = Set.copyOf(branches); }
    }

    /** Resolve a live authenticated session on every call. Return null if unknown or expired.
     * Never construct a grant from the roles or assignments supplied by the UI. */
    @FunctionalInterface
    public interface Authority {
        Grant resolve(SessionContext session) throws ServiceException;
    }

    private final BranchDAO dao;
    private final Authority authority;

    public BranchService(BranchDAO dao, Authority authority) {
        this.dao = Objects.requireNonNull(dao);
        this.authority = Objects.requireNonNull(authority);
    }

    public List<BranchDTO> getBranches(SessionContext session) throws ServiceException {
        Grant grant = requireEmployee(authority, session);
        boolean all = grant.role() == Role.ADMIN;
        if (!all && grant.branches().isEmpty()) return List.of();
        try {
            return dao.getBranches().stream()
                    .filter(b -> all || grant.branches().contains(b.getId()))
                    .map(b -> new BranchDTO(b.getId(), b.getCode(), b.getName(),
                            b.getAddress(), b.getPhone(), Boolean.TRUE.equals(b.getIsActive())))
                    .toList();
        } catch (SQLException ex) {
            throw new ServiceException(ex.getErrorCode(), "Không thể tải danh sách cơ sở.");
        }
    }

    static Grant requireEmployee(Authority authority, SessionContext session) throws ServiceException {
        if (session == null || !session.isEmployee() || session.getUserId() <= 0) throw denied();
        Grant grant = authority.resolve(session);
        if (grant == null || grant.userId() != session.getUserId() ||
                grant.role() == null || grant.role() != session.getRole()) throw denied();
        if (grant.role() == Role.TENANT) throw denied();
        return grant;
    }
    private static ServiceException denied() {
        return new ServiceException(229, "Phiên không hợp lệ hoặc không có quyền xem cơ sở.");
    }
}
