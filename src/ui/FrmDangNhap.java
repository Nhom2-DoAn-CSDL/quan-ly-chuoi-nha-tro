package ui;

import java.awt.*;
import javax.swing.*;
import service.AuthService;

public class FrmDangNhap extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;
    private final AuthService authService = new AuthService();

    public FrmDangNhap() {
        setTitle("Đăng Nhập - Quản Lý Chuỗi Nhà Trọ");
        setSize(420, 260);
        setLocationRelativeTo(null); // Căn giữa màn hình
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initUI();
    }

    private void initUI() {
    
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(0, 102, 204));
        mainPanel.add(lblTitle, BorderLayout.NORTH);


        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        JLabel lblUser = new JLabel("Tên đăng nhập:");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        formPanel.add(lblUser);
        formPanel.add(txtUsername);
        formPanel.add(lblPass);
        formPanel.add(txtPassword);
        mainPanel.add(formPanel, BorderLayout.CENTER);

     
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogin.setBackground(new Color(0, 123, 255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setPreferredSize(new Dimension(115, 34));

        btnExit = new JButton("Thoát");
        btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnExit.setPreferredSize(new Dimension(90, 34));

        btnPanel.add(btnLogin);
        btnPanel.add(btnExit);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        btnLogin.addActionListener(e -> xuLyDangNhap());
        btnExit.addActionListener(e -> System.exit(0));


        getRootPane().setDefaultButton(btnLogin);
    }

    private void xuLyDangNhap() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        String ketQua = authService.login(username, password);

        if ("STAFF".equals(ketQua)) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công với quyền Nhân viên / Admin!");
         
        } else if ("TENANT".equals(ketQua)) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công với quyền Khách thuê!");
       
        } else {
            JOptionPane.showMessageDialog(this, ketQua, "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmDangNhap().setVisible(true));
    }
}