package service;

import config.DBConnection;
import java.math.BigDecimal;
import java.util.*;
import ui.contract.*;
import ui.contract.Models.*;

public final class InvoiceReadTest {
    private static final Map<SessionContext,BranchService.Grant> grants = new IdentityHashMap<>();
    private static final InvoiceService service = new InvoiceService(grants::get);
    private static SessionContext fixture(Role role, Long... ids) {
        var session = new SessionContext(role==Role.TENANT ? ActorType.TENANT : ActorType.STAFF,
                role,9,"test","test",List.of(1L,2L,3L),null);
        grants.put(session,new BranchService.Grant(9,role,Set.of(ids)));
        return session;
    }
    private static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    private static List<InvoiceDTO> list(SessionContext s, Long branch) throws ServiceException {
        return service.getInvoices(s,branch,null,null,null);
    }
    private static void deny(SessionContext s,Long branch) throws Exception {
        try { list(s,branch); throw new AssertionError(); }
        catch (ServiceException e) { check(e.getErrorCode()==229); }
    }
    public static void main(String[] args) throws Exception {
        deny(null,null);
        deny(fixture(Role.TENANT,1L),1L);
        var none=fixture(Role.STAFF);
        check(list(none,null).isEmpty());
        deny(none,1L);
        deny(fixture(Role.MANAGER,2L),1L);
        var fake=fixture(Role.ADMIN);
        grants.remove(fake);
        deny(fake,null);
        var admin=fixture(Role.ADMIN);
        try { service.getInvoices(admin,null,2026,13,null); throw new AssertionError(); }
        catch (ServiceException e) { check(e.getErrorCode()==0); }
        System.out.println("PASS invoice offline authorization and invalid period");
        if (!Arrays.equals(args,new String[]{"--demo"})) return;
        var expected=new HashMap<Long,Long>();
        try (var c=DBConnection.getConnection(); var q=c.prepareStatement("SELECT DB_NAME(),SERVERPROPERTY('InstanceName')");var r=q.executeQuery()) {
            check(r.next() && "QuanLyNhaTro_Diep_Chien".equals(r.getString(1)) && "SQLEXPRESS01".equals(r.getString(2)));
            try(var p=c.prepareStatement("SELECT i.id,r.branch_id FROM dbo.invoices i JOIN dbo.contracts c ON c.id=i.contract_id JOIN dbo.rooms r ON r.id=c.room_id");var rows=p.executeQuery()) {
                while(rows.next()) expected.put(rows.getLong(1),rows.getLong(2));
            }
        }
        var all=list(admin,null);
        check(all.size()==120 && all.size()==expected.size());
        int lines=0, receipts=0;
        for(var i:all) {
            check(Objects.equals(expected.remove(i.id()),i.branchId()));
            check(i.lines().stream().map(InvoiceLineDTO::lineAmount).reduce(BigDecimal.ZERO,BigDecimal::add).compareTo(i.totalAmount())==0);
            check(i.payments().stream().map(PaymentDTO::amount).reduce(BigDecimal.ZERO,BigDecimal::add).compareTo(i.paidAmount())==0);
            check(i.payments().stream().allMatch(p->p.invoiceId()==i.id() && p.invoiceNo().equals(i.invoiceNo())));
            lines+=i.lines().size(); receipts+=i.payments().size();
        }
        check(lines==480 && receipts==120);
        var ids=all.stream().map(InvoiceDTO::branchId).distinct().toList();
        check(ids.size()==3);
        for(var role:List.of(Role.MANAGER,Role.STAFF)) {
            var actor=fixture(role,ids.get(0));
            var subset=all.stream().filter(i->i.branchId()==ids.get(0)).toList();
            check(list(actor,null).equals(subset) && list(actor,ids.get(0)).equals(subset));
            deny(actor,ids.get(1));
            var sample=subset.get(0);
            var filtered=service.getInvoices(actor,ids.get(0),sample.billingYear(),sample.billingMonth(),sample.status());
            check(!filtered.isEmpty() && filtered.equals(subset.stream().filter(i->i.billingYear()==sample.billingYear()
                    && i.billingMonth()==sample.billingMonth() && i.status()==sample.status()).toList()));
            grants.remove(actor);
            deny(actor,null);
            System.out.println("PASS invoices "+role+" scope="+subset.size()+" revoked and cross-branch denied");
        }
        for(var status:InvoiceStatus.values()) {
            var byStatus=service.getInvoices(admin,null,null,null,status);
            check(byStatus.equals(all.stream().filter(i->i.status()==status).toList()));
            System.out.println(status+"="+byStatus.size());
        }
        check(service.getInvoices(admin,null,null,11,null).size()==24);
        check(service.getInvoices(admin,null,2025,null,null).isEmpty());
        System.out.println("PASS invoices=120 lines="+lines+" receipts="+receipts+" totals matched");
    }
}
