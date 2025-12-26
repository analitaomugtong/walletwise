package ui.user;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordForm extends JDialog {

    JPasswordField txtOld = new JPasswordField();
    JPasswordField txtNew = new JPasswordField();
    JPasswordField txtConfirm = new JPasswordField();
    JButton btnSave = new JButton("UPDATE PASSWORD");

    User user;

   public ChangePasswordForm(JFrame parent, User u){
    super(parent,"Change Password",true);
    user = u;

    setSize(380,390);
    setLayout(null);
    setLocationRelativeTo(parent);

    // LOGO (MAS MALAKI)
    ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
    Image img = icon.getImage().getScaledInstance(110,80,Image.SCALE_SMOOTH);
    JLabel logo = new JLabel(new ImageIcon(img));
    logo.setBounds(135,10,110,80);
    add(logo);

    // TAGLINE
    JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER);
    tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
    tagline.setForeground(new Color(0,128,128));
    tagline.setBounds(40,90,300,20);
    add(tagline);

    int y = 130;

    add(lbl("Current Password",40,y));
    txtOld.setBounds(40,y+25,260,30);
    add(txtOld);

    y += 55;
    add(lbl("New Password",40,y));
    txtNew.setBounds(40,y+25,260,30);
    add(txtNew);

    y += 55;
    add(lbl("Confirm Password",40,y));
    txtConfirm.setBounds(40,y+25,260,30);
    add(txtConfirm);

    // BUTTON – MAY SPACE NA
    btnSave.setBounds(100,y+65,180,38);
    btnSave.setBackground(new Color(0,128,128));
    btnSave.setForeground(Color.WHITE);
    btnSave.setFocusPainted(false);
    add(btnSave);

    btnSave.addActionListener(e->update());
}

    JLabel lbl(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,200,20);
        return l;
    }

    void update(){
        String oldP = String.valueOf(txtOld.getPassword());
        String newP = String.valueOf(txtNew.getPassword());
        String conf = String.valueOf(txtConfirm.getPassword());

        if(oldP.isEmpty()||newP.isEmpty()||conf.isEmpty()){
            JOptionPane.showMessageDialog(this,"All fields required");
            return;
        }

        if(!newP.equals(conf)){
            JOptionPane.showMessageDialog(this,"Passwords do not match");
            return;
        }

        int ok = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to change your password?",
            "Confirm Password Change",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if(ok != JOptionPane.YES_OPTION) return;

        if(!UserDAO.changePassword(user.id, oldP, newP)){
            JOptionPane.showMessageDialog(this,"Current password is incorrect");
            return;
        }

        JOptionPane.showMessageDialog(this,"Password updated successfully.");
        dispose();
    }
}
