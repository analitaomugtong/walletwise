package ui.auth;

import dao.UserDAO;
import javax.swing.*;

public class ForgotPasswordForm extends JFrame {

    JTextField txtValue = new JTextField();
    JPasswordField txtNew = new JPasswordField();
    JPasswordField txtConfirm = new JPasswordField();
    JButton btnReset = new JButton("RESET PASSWORD");

    public ForgotPasswordForm(){
        setTitle("Reset Password - WalletWise QA");
        setSize(350,300);
        setLocationRelativeTo(null);
        setLayout(null);

        add(new JLabel("Email or Mobile No")).setBounds(40,30,200,25);
        add(txtValue).setBounds(40,55,250,25);

        add(new JLabel("New PIN")).setBounds(40,90,200,25);
        add(txtNew).setBounds(40,115,250,25);

        add(new JLabel("Confirm PIN")).setBounds(40,150,200,25);
        add(txtConfirm).setBounds(40,175,250,25);

        add(btnReset).setBounds(80,215,180,30);

        btnReset.addActionListener(e->reset());
    }

    void reset(){
        String pin = String.valueOf(txtNew.getPassword());
        String conf = String.valueOf(txtConfirm.getPassword());

        if(!pin.equals(conf)){
            JOptionPane.showMessageDialog(this,"PIN does not match!");
            return;
        }

        if(UserDAO.resetPassword(txtValue.getText(), pin)){
            JOptionPane.showMessageDialog(this,"Password updated successfully!");
            dispose();
        }else{
            JOptionPane.showMessageDialog(this,"Account not found!");
        }
    }
}

