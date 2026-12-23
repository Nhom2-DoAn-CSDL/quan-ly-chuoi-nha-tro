import config.DBConnection;
import service.JdbcBackendGateway;
import ui.LoginDialog;
import ui.MainFrame;
import ui.contract.BackendGateway;
import ui.mock.MockBackendAdapter;
import ui.theme.AppTheme;

import javax.swing.*;

/**
 * Diem khoi chay ung dung Quan ly chuoi nha tro (Java Swing + FlatLaf + JDBC SQL Server).
 *
 * Tu dong phat hien ket noi SQL Server:
 *  - Neu co application.properties trong resources VA ket noi duoc QuanLyChuoiNhaTro -> dung JdbcBackendGateway (du lieu that).
 *  - Neu chua cau hinh / chua bat SQL Server -> tu dong chuyen MockBackendAdapter (che do Demo, co nhan canh bao ro).
 *  - Co the ep che do demo bang tham so: --demo
 */
public class Main {
    public static void main(String[] args) {
        boolean forceDemo = args.length > 0 && "--demo".equalsIgnoreCase(args[0]);
        SwingUtilities.invokeLater(() -> {
            AppTheme.setup(false);
            BackendGateway gateway = resolveGateway(forceDemo);
            openLogin(gateway);
        });
    }

    private static BackendGateway resolveGateway(boolean forceDemo) {
        if (!forceDemo && DBConnection.hasConfigFile()) {
            String dbName = DBConnection.getDatabaseNameSafe();
            if (dbName != null) {
                System.out.println("[LIVE] Da ket noi SQL Server database: " + dbName);
                return new JdbcBackendGateway();
            } else {
                System.err.println("[WARN] Co application.properties nhung chua ket noi duoc SQL Server -> mo che do Demo.");
            }
        }
        return new MockBackendAdapter();
    }

    private static void openLogin(BackendGateway gateway) {
        LoginDialog login = new LoginDialog(gateway, session -> {
            MainFrame main = new MainFrame(gateway, session, () -> openLogin(gateway));
            main.setVisible(true);
        });
        login.setVisible(true);
    }
}
