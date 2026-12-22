package service;

import config.DBConnection;
import java.util.*;
import ui.contract.*;
import ui.contract.Models.*;

public final class RoomReadTest {
    private static final Map<SessionContext,BranchService.Grant> grants = new IdentityHashMap<>();
    private static final RoomService service = new RoomService(grants::get);

    private static SessionContext fixture(Role role, Long... ids) {
        var s = new SessionContext(role == Role.TENANT ? ActorType.TENANT : ActorType.STAFF,
                role, 8, "test", "test", List.of(1L,2L,3L), null);
        grants.put(s, new BranchService.Grant(8, role, Set.of(ids)));
        return s;
    }

    private static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    private static void denied(SessionContext s, Long id) throws Exception {
        try { service.getRooms(s,id); throw new AssertionError("Expected denial"); }
        catch (ServiceException e) { check(e.getErrorCode()==229); }
    }

    public static void main(String[] args) throws Exception {
        denied(null,null);
        var tenant = fixture(Role.TENANT,1L);
        denied(tenant,null); denied(tenant,1L);
        var expired = fixture(Role.ADMIN);
        grants.remove(expired);
        denied(expired,null);
        var none = fixture(Role.STAFF);
        check(service.getRooms(none,null).isEmpty());
        denied(none,1L);
        denied(fixture(Role.MANAGER,1L),2L);
        denied(fixture(Role.ADMIN),0L);
        System.out.println("PASS rooms offline tenant, expired, missing and wrong scope");
        if (!Arrays.equals(args,new String[]{"--demo"})) return;
        Map<Long,Long> expected = new HashMap<>();
        try (var c=DBConnection.getConnection();var q=c.createStatement()) {
            try(var r=q.executeQuery("SELECT DB_NAME(),SERVERPROPERTY('InstanceName')")) {
                check(r.next() && "QuanLyNhaTro_Diep_Chien".equals(r.getString(1))
                        && "SQLEXPRESS01".equals(r.getString(2)));
            }
            try(var r=q.executeQuery("SELECT id,branch_id FROM dbo.rooms")) {
                while(r.next()) expected.put(r.getLong(1),r.getLong(2));
            }
        }
        var admin=fixture(Role.ADMIN);
        var rooms=service.getRooms(admin,null);
        check(rooms.size()==30 && expected.size()==rooms.size());
        for (var r:rooms) {
            check(Objects.equals(expected.remove(r.id()),r.branchId()));
            check(r.currentRate()!=null && r.maxOccupants()>0 && r.totalDebt()!=null);
            if(r.activeContractId()==null) check(r.tenantPhone()==null && r.agreedRent()==null);
            else check(r.tenantName()!=null && r.agreedRent()!=null);
        }
        var ids=rooms.stream().map(RoomDTO::branchId).distinct().toList();
        check(ids.size()==3);
        for(var role:List.of(Role.MANAGER,Role.STAFF)) {
            var s=fixture(role,ids.get(0));
            var subset=rooms.stream().filter(r->r.branchId()==ids.get(0)).toList();
            check(service.getRooms(s,null).equals(subset));
            check(service.getRooms(s,ids.get(0)).equals(subset));
            check(service.getRooms(admin,ids.get(0)).equals(subset));
            denied(s,ids.get(1));
            grants.put(s,new BranchService.Grant(8,role,Set.of(ids.get(0),ids.get(1))));
            check(service.getRooms(s,null).equals(rooms.stream().filter(r->r.branchId()!=ids.get(2)).toList()));
            grants.remove(s);
            denied(s,null);
            System.out.println("PASS "+role+" assigned="+subset.size()+" wrong=denied null=restricted");
        }
        System.out.println("PASS rooms SQL count="+rooms.size()+" branches="+ids.size());
    }
}
