package dao;

import config.DBConnection;
import ui.contract.Models.*;
import java.sql.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Internal projection for the trusted backend. One scoped query, no cross-product of lines and receipts. */
public final class InvoiceDAO {
    private static final String SQL = """
        SELECT i.id,i.invoice_no,i.contract_id,c.contract_no,r.branch_id,b.name AS branch_name,
               r.room_code,t.full_name AS tenant_name,i.billing_year,i.billing_month,i.period_from,
               i.period_to,i.total_amount,i.paid_amount,i.status,i.issued_at,i.due_date,d.*
        FROM dbo.invoices i
        JOIN dbo.contracts c ON c.id=i.contract_id
        JOIN dbo.rooms r ON r.id=c.room_id
        JOIN dbo.branches b ON b.id=r.branch_id
        JOIN dbo.tenants t ON t.id=c.tenant_id
        OUTER APPLY (
            SELECT l.line_no,l.line_type,l.description,l.quantity,l.unit_price,l.line_amount,
                   NULL AS payment_id,NULL AS receipt_no,NULL AS amount,NULL AS payment_method,
                   NULL AS paid_at,NULL AS received_by_name,NULL AS note
            FROM dbo.invoice_lines l WHERE l.invoice_id=i.id
            UNION ALL
            SELECT NULL,NULL,NULL,NULL,NULL,NULL,p.id,p.receipt_no,p.amount,p.payment_method,
                   p.paid_at,u.full_name,p.note
            FROM dbo.payments p LEFT JOIN dbo.staff_users u ON u.id=p.received_by
            WHERE p.invoice_id=i.id
        ) d
        WHERE 1=1
        """;

    public List<InvoiceDTO> read(boolean all, Set<Long> ids, Integer year, Integer month,
                                 InvoiceStatus status) throws SQLException {
        if (!all && ids.isEmpty()) return List.of();
        String sql = SQL;
        if (!all) sql += " AND r.branch_id IN (" +
                String.join(",", Collections.nCopies(ids.size(), "?")) + ")";
        if (year != null) sql += " AND i.billing_year=?";
        if (month != null) sql += " AND i.billing_month=?";
        if (status != null) sql += " AND i.status=?";
        sql += " ORDER BY i.billing_year DESC,i.billing_month DESC,r.room_code,i.id,d.line_no,d.paid_at,d.payment_id";
        var invoices = new ArrayList<InvoiceDTO>();
        try (var c=DBConnection.getConnection(); var q=c.prepareStatement(sql)) {
            int n=1;
            if (!all) for (long id:ids) q.setLong(n++,id);
            if (year != null) q.setInt(n++,year);
            if (month != null) q.setInt(n++,month);
            if (status != null) q.setString(n,status.name());
            try (var r=q.executeQuery()) {
                boolean more=r.next();
                while (more) {
                    long id=r.getLong("id"), branch=r.getLong("branch_id");
                    if (!all && !ids.contains(branch)) throw new SQLException("Unexpected scope");
                    String number=r.getString("invoice_no");
                    var lines=new ArrayList<InvoiceLineDTO>();
                    var payments=new ArrayList<PaymentDTO>();
                    var header=new InvoiceDTO(id,number,r.getLong("contract_id"),r.getString("contract_no"),
                            branch,r.getString("branch_name"),r.getString("room_code"),r.getString("tenant_name"),
                            r.getInt("billing_year"),r.getInt("billing_month"),
                            r.getObject("period_from",LocalDate.class),r.getObject("period_to",LocalDate.class),
                            r.getBigDecimal("total_amount"),r.getBigDecimal("paid_amount"),
                            InvoiceStatus.valueOf(r.getString("status")),r.getObject("issued_at",LocalDateTime.class),
                            r.getObject("due_date",LocalDate.class),Collections.unmodifiableList(lines),
                            Collections.unmodifiableList(payments));
                    do {
                        if (r.getObject("line_no") != null)
                            lines.add(new InvoiceLineDTO(r.getInt("line_no"),r.getString("line_type"),
                                    r.getString("description"),r.getBigDecimal("quantity"),
                                    r.getBigDecimal("unit_price"),r.getBigDecimal("line_amount")));
                        if (r.getObject("payment_id") != null)
                            payments.add(new PaymentDTO(r.getLong("payment_id"),r.getString("receipt_no"),id,number,
                                    r.getBigDecimal("amount"),PaymentMethod.valueOf(r.getString("payment_method")),
                                    r.getObject("paid_at",LocalDateTime.class),r.getString("received_by_name"),
                                    r.getString("note")));
                        more=r.next();
                    } while (more && r.getLong("id")==id);
                    invoices.add(header);
                }
            }
        }
        return List.copyOf(invoices);
    }
}
