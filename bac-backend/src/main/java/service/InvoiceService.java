package service;

import dao.InvoiceDAO;
import ui.contract.Models.*;
import ui.contract.ServiceException;
import ui.contract.SessionContext;
import java.sql.SQLException;
import java.util.*;

public final class InvoiceService {
    private final BranchService.Authority authority;
    private final InvoiceDAO dao = new InvoiceDAO();

    public InvoiceService(BranchService.Authority authority) {
        this.authority = Objects.requireNonNull(authority);
    }

    public List<InvoiceDTO> getInvoices(SessionContext session, Long branchId, Integer year,
                                        Integer month, InvoiceStatus status) throws ServiceException {
        var grant = BranchService.requireEmployee(authority, session);
        boolean admin = grant.role() == Role.ADMIN;
        if (branchId != null && (branchId <= 0 || (!admin && !grant.branches().contains(branchId))))
            throw new ServiceException(229, "Không có quyền xem hóa đơn của cơ sở này.");
        if ((month != null && (month < 1 || month > 12)) || (year != null && (year < 1 || year > 9999)))
            throw new ServiceException("Kỳ hóa đơn không hợp lệ.");
        var ids = branchId == null ? grant.branches() : Set.of(branchId);
        if (!admin && ids.isEmpty()) return List.of();
        try {
            return dao.read(admin && branchId == null, ids, year, month, status);
        } catch (SQLException e) {
            throw new ServiceException(e.getErrorCode(), "Không thể đọc hóa đơn.");
        } catch (IllegalArgumentException e) {
            throw new ServiceException("Trạng thái hóa đơn hoặc phương thức thanh toán không hợp lệ.");
        }
    }
}
