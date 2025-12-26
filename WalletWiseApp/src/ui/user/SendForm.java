package ui.user;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;

import java.awt.Font;

import javax.swing.*;

public class SendForm extends JDialog {

    User user;

    JComboBox<String> cmbType = new JComboBox<>(new String[]{"E-WALLET","BANK"});
    JTextField txtAcc = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtAmt = new JTextField();
    JButton btnSend = new JButton("SEND");

   public SendForm(JFrame parent, User u){
    super(parent,"Send Money",true);
    user = u;

    setSize(380,420);
    setLayout(null);
    setLocationRelativeTo(parent);

    // LOGO – MAS MALAKI
    ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
    ImageIcon scaled = new ImageIcon(icon.getImage().getScaledInstance(110,80,java.awt.Image.SCALE_SMOOTH));
    JLabel lblLogo = new JLabel(scaled);
    lblLogo.setBounds(135,10,110,80);
    add(lblLogo);

    // TAGLINE
    JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER);
     tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
    tagline.setForeground(new java.awt.Color(0,128,128));
    tagline.setBounds(40,95,300,20);
    add(tagline);

    int y = 130;

    add(lbl("Send via",30,y));
    cmbType.setBounds(150,y,180,30);
    add(cmbType);

    y+=45;
    add(lbl("Account / Mobile No",30,y));
    txtAcc.setBounds(150,y,180,30);
    add(txtAcc);

    y+=40;
    add(lbl("Recipient Name",30,y));
    txtName.setBounds(150,y,180,30);
    add(txtName);

    y+=40;
    add(lbl("Amount",30,y));
    txtAmt.setBounds(150,y,180,30);
    add(txtAmt);

    btnSend.setBounds(120,y+55,140,40);
    btnSend.setBackground(new java.awt.Color(0,128,128));
    btnSend.setForeground(java.awt.Color.WHITE);
    btnSend.setFocusPainted(false);
    add(btnSend);

    btnSend.addActionListener(e->send());
    txtAmt.addActionListener(e->send());
}


    JLabel lbl(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,120,25);
        return l;
    }

    void send(){
            if(!"APPROVED".equals(UserDAO.getStatusById(user.id))){
        JOptionPane.showMessageDialog(this,
            "Your account is currently " + UserDAO.getStatusById(user.id));
        dispose();
        return;
    }

        double amt;

        try{
            amt = Double.parseDouble(txtAmt.getText());
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid amount");
            return;
        }

        String acc = txtAcc.getText();
        String name = txtName.getText();
        String channel = cmbType.getSelectedItem().toString();

        if(acc.isEmpty() || name.isEmpty()){
            JOptionPane.showMessageDialog(this,"Recipient fields required");
            return;
        }

        if(channel.equals("E-WALLET") && acc.length()!=11){
            JOptionPane.showMessageDialog(this,"Mobile must be 11 digits");
            return;
        }

        if(channel.equals("BANK") && acc.length()>17){
            JOptionPane.showMessageDialog(this,"Bank account max 17 digits");
            return;
        }

        if(UserDAO.getBalance(user.id) < amt){
            JOptionPane.showMessageDialog(this,"Insufficient balance");
            return;
        }

        int ok = JOptionPane.showConfirmDialog(this,
            "Send ₱"+amt+" to "+name+" ?",
            "Confirm Transfer", JOptionPane.YES_NO_OPTION);

        if(ok!=JOptionPane.YES_OPTION) return;

       String ref = TransactionDAO.sendMoney(user.id, channel, acc, amt);
if(ref==null){
    JOptionPane.showMessageDialog(this,"Transaction failed.");
    return;
}

UserDAO.recomputeBalance(user.id);
        JOptionPane.showMessageDialog(this,
            "Transfer successful!\nReference No:\n"+ref
        );
        dispose();
    }
    
}
