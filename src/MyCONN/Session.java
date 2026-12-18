package MyCONN;

import model.StaffUser;
import model.Tenant;

public class Session {
    public static StaffUser currentStaff = null;
    public static Tenant currentTenant = null;

    public static void logout() {
        currentStaff = null;
        currentTenant = null;
    }

    public static boolean isLoggedIn() {
        return currentStaff != null || currentTenant != null;
    }
}