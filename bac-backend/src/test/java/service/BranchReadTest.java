package service;

import config.DBConnection;
import dao.BranchDAO;
import model.Branch;
import ui.contract.Models.*;
import ui.contract.*;
import java.util.*;
import java.sql.SQLException;

public final class BranchReadTest {
    // Strictly test-only. No mock login or UI code is ever started.
    private static final Map<SessionContext, BranchService.Grant> grants = new IdentityHashMap<>();
    private static SessionContext fixture(Role role, Long... ids) {
        var session = new SessionContext(role == Role.TENANT ? ActorType.TENANT : ActorType.STAFF,
                role, 7, "test", "test", List.of(1L, 2L, 3L), null);
        grants.put(session, new BranchService.Grant(7, role, Set.of(ids)));
        return session;
    }
    private static void check(boolean ok) { if (!ok) throw new AssertionError(); }
    private static void denied(BranchService service, SessionContext session) throws Exception {
        try { service.getBranches(session); throw new AssertionError("Access unexpectedly granted"); }
        catch (ServiceException ex) { check(ex.getErrorCode() == 229); }
    }

    public static void main(String[] args) throws Exception {
        int[] calls = {0};
        var service = new BranchService(new BranchDAO() {
            public List<Branch> getBranches() {
                calls[0]++;
                var b = new Branch();
                b.setId(2L); b.setCode("B"); b.setName("Second"); b.setIsActive(false);
                return List.of(b);
            }
        }, grants::get);
        denied(service, null);
        denied(service, fixture(Role.TENANT, 2L));
        var fake = fixture(Role.ADMIN);
        grants.remove(fake);
        denied(service, fake);
        var elevated = fixture(Role.ADMIN);
        grants.put(elevated, new BranchService.Grant(7, Role.STAFF, Set.of(2L)));
        denied(service, elevated);
        var wrong = fixture(Role.ADMIN);
        grants.put(wrong, new BranchService.Grant(8, Role.ADMIN, Set.of()));
        denied(service, wrong);
        check(service.getBranches(fixture(Role.STAFF)).isEmpty());
        check(calls[0] == 0);
        check(service.getBranches(fixture(Role.STAFF, 1L)).isEmpty());
        var manager = fixture(Role.MANAGER, 2L);
        check(service.getBranches(manager).equals(List.of(new BranchDTO(2,"B","Second",null,null,false))));
        grants.remove(manager);
        denied(service, manager);
        var failure = new BranchService(new BranchDAO() {
            public List<Branch> getBranches() throws SQLException {
                throw new SQLException("private-detail","S0001",547);
            }
        }, grants::get);
        try { failure.getBranches(fixture(Role.ADMIN)); throw new AssertionError(); }
        catch (ServiceException e) { check(e.getErrorCode()==547 && !e.getMessage().contains("private-detail")); }
        System.out.println("PASS offline authorization, revocation, DTO, SQL error");
        if (Arrays.equals(args,new String[]{"--demo"})) demo();
    }

    private static void demo() throws Exception {
        var expected = new ArrayList<BranchDTO>();
        try (var c=DBConnection.getConnection(); var s=c.createStatement()) {
            try (var r=s.executeQuery("SELECT DB_NAME()")) {
                check(r.next() && "QuanLyNhaTro_Diep_Chien".equals(r.getString(1)));
            }
            try (var r=s.executeQuery("SELECT id, code, name, address, phone, is_active FROM dbo.branches ORDER BY code")) {
                while(r.next()) expected.add(new BranchDTO(r.getLong(1),r.getString(2),r.getString(3),
                        r.getString(4),r.getString(5),r.getBoolean(6)));
            }
        }
        check(expected.size() >= 2);
        var service = new BranchService(new BranchDAO(), grants::get);
        check(service.getBranches(fixture(Role.ADMIN)).equals(expected));
        for (Role role : List.of(Role.MANAGER,Role.STAFF)) {
            var one = expected.get(0);
            check(service.getBranches(fixture(role,one.id())).equals(List.of(one)));
        }
        denied(service,fixture(Role.TENANT));
        System.out.println("PASS demo DTOs="+expected.size()+" manager=1 staff=1 tenant=denied");
    }
}
