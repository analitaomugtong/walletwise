package ui.auth;

import dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class SignupForm extends JFrame {

    JTextField txtName = new JTextField();
    JTextField txtEmail = new JTextField();
    JTextField txtPhone = new JTextField();
    JPasswordField txtPin = new JPasswordField();
    JPasswordField txtConfirm = new JPasswordField();

    JButton btnSignup = new JButton("SIGN UP");
    JButton btnBack = new JButton("BACK TO LOGIN");

    Color teal = new Color(0,128,128);
    Color gold = new Color(212,175,55);

    public SignupForm(){

        setTitle("WalletWise QA - Sign Up");
        setSize(420,520);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // LOGO
        ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
Image img = icon.getImage().getScaledInstance(160,120,Image.SCALE_SMOOTH);
JLabel lblLogo = new JLabel(new ImageIcon(img));
lblLogo.setBounds(130,10,160,120);
add(lblLogo);

// TAGLINE
JLabel lblTagline = new JLabel("Spend wisely. Save smarter.");
lblTagline.setFont(new Font("Segoe UI", Font.ITALIC, 12));
lblTagline.setForeground(new Color(0,128,128));
lblTagline.setBounds(130,125,200,20);
add(lblTagline);

        int y = 155;
        add(new JLabel("Full Name:")).setBounds(60,y,100,20);
        txtName.setBounds(160,y,200,30);
        add(txtName);

        y+=45;
        add(new JLabel("Email:")).setBounds(60,y,100,20);
        txtEmail.setBounds(160,y,200,30);
        add(txtEmail);

        y+=45;
        add(new JLabel("Mobile No:")).setBounds(60,y,100,20);
        txtPhone.setBounds(160,y,200,30);
        add(txtPhone);

        y+=45;
        add(new JLabel("PIN:")).setBounds(60,y,100,20);
        txtPin.setBounds(160,y,200,30);
        add(txtPin);

        y+=45;
        add(new JLabel("Confirm PIN:")).setBounds(60,y,100,20);
        txtConfirm.setBounds(160,y,200,30);
        add(txtConfirm);

        // BUTTONS (magkatabi)
        btnSignup.setBounds(80,380,120,40);
        btnSignup.setBackground(teal);
        btnSignup.setForeground(Color.WHITE);
        btnSignup.setFocusPainted(false);

        btnBack.setBounds(220,380,120,40);
        btnBack.setBackground(gold);
        btnBack.setFocusPainted(false);

        add(btnSignup);
        add(btnBack);

        btnBack.addActionListener(e->{
            dispose();
            new LoginForm().setVisible(true);
        });

        btnSignup.addActionListener(e->signup());
    }

    void signup(){

        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String pin = String.valueOf(txtPin.getPassword());
        String confirm = String.valueOf(txtConfirm.getPassword());

        if(name.isEmpty() || email.isEmpty() || phone.isEmpty() || pin.isEmpty()){
            JOptionPane.showMessageDialog(this,"All fields are required.");
            return;
        }

        if(!pin.equals(confirm)){
            JOptionPane.showMessageDialog(this,"PIN does not match.");
            return;
        }

        // duplicate validation
        if(UserDAO.exists(email, phone)){
            JOptionPane.showMessageDialog(this,"Email or Mobile already registered.");
            return;
        }

        int confirmBox = JOptionPane.showConfirmDialog(
                this,
                "Confirm registration?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if(confirmBox != JOptionPane.YES_OPTION) return;

        if(UserDAO.register(name,email,phone,pin)){
            JOptionPane.showMessageDialog(this,"Account created! Wait for admin approval.");
            dispose();
            new LoginForm().setVisible(true);
        }else{
            JOptionPane.showMessageDialog(this,"Registration failed.");
        }
    }
}
