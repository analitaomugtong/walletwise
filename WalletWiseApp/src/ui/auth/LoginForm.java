package ui.auth;

import dao.UserDAO;
import model.User;
import ui.admin.AdminDashboard;
import ui.user.UserDashboard;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    JTextField txtValue = new JTextField();
    JPasswordField txtPass = new JPasswordField();
    JCheckBox chkShow = new JCheckBox("Show PIN");

    JButton btnLogin = new JButton("LOGIN");
    JButton btnSignup = new JButton("SIGN UP");

    Color teal = new Color(0,128,128);
    Color gold = new Color(212,175,55);

    public LoginForm(){

        setTitle("WalletWise QA - Login");
        setSize(420,500);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
        Image img = icon.getImage().getScaledInstance(160, 140, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(img));
        lblLogo.setBounds(150,20,120,140);
        add(lblLogo);

        JLabel lblTag = new JLabel("Spend Wisely. Save Smarter.");
        lblTag.setFont(new Font("Segoe UI",Font.ITALIC,12));
        lblTag.setForeground(teal);
        lblTag.setBounds(120,140,220,20);
        add(lblTag);

        add(new JLabel("Email or Mobile No")).setBounds(60,190,200,20);
        txtValue.setBounds(60,210,300,30);
        add(txtValue);

        add(new JLabel("PIN / Password")).setBounds(60,250,200,20);
        txtPass.setBounds(60,270,300,30);
        add(txtPass);

        chkShow.setBounds(60,305,120,20);
        add(chkShow);

        chkShow.addActionListener(e ->
            txtPass.setEchoChar(chkShow.isSelected() ? (char)0 : '•')
        );

        btnLogin.setBounds(60,340,140,40);
        btnLogin.setBackground(teal);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        add(btnLogin);

        btnSignup.setBounds(220,340,140,40);
        btnSignup.setBackground(gold);
        btnSignup.setFocusPainted(false);
        add(btnSignup);

        JLabel lblForgot = new JLabel("<html><u>Forgot password?</u></html>");
        lblForgot.setForeground(Color.GRAY);
        lblForgot.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblForgot.setBounds(60,390,120,20);
        add(lblForgot);

        lblForgot.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                new ForgotPasswordForm().setVisible(true);
            }
        });

        JLabel lblNoAcc = new JLabel("No account yet? Click Sign up");
        lblNoAcc.setForeground(teal);
        lblNoAcc.setBounds(180,390,200,20);
        add(lblNoAcc);

        btnLogin.addActionListener(e -> login());
        txtPass.addActionListener(e -> login());

        btnSignup.addActionListener(e -> {
            dispose();
            new SignupForm().setVisible(true);
        });
    }

    private void login(){

        if(txtValue.getText().isEmpty() || txtPass.getPassword().length == 0){
            JOptionPane.showMessageDialog(this,"Please enter email/phone and password.");
            return;
        }

        User u = UserDAO.login(
            txtValue.getText(),
            String.valueOf(txtPass.getPassword())
        );

        if(u == null){
            JOptionPane.showMessageDialog(this,"Invalid credentials or account not approved.");
            return;
        }

        dispose();
        if("ADMIN".equals(u.role))
            new AdminDashboard(u).setVisible(true);
        else
            new UserDashboard(u).setVisible(true);
    }
}
