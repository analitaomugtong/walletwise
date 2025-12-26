package ui.user;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class PayBillForm extends JDialog {

    JComboBox<String> cmbType = new JComboBox<>(new String[]{
        "Electric Utilities","Water Utilities","Cable / Internet","Credit Card","Loans"
    });

    JTextField txtAcc = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtAmt = new JTextField();
    JTextField txtEmail = new JTextField();
    JButton btnPay = new JButton("PAY BILL");

    User user;

    public PayBillForm(JFrame parent, User u){
    super(parent,"Pay Bills",true);
    user = u;

    setSize(380,440);
    setLayout(null);
    setLocationRelativeTo(parent);

    // LOGO
    ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
    Image img = icon.getImage().getScaledInstance(100,70,Image.SCALE_SMOOTH);
    JLabel logo = new JLabel(new ImageIcon(img));
    logo.setBounds(140,10,100,70);
    add(logo);

    JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER);
    tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
    tagline.setForeground(new Color(0,128,128));
    tagline.setBounds(40,80,300,20);
    add(tagline);

    int y = 115;

    add(lbl("Bill Type",30,y));
    cmbType.setBounds(150,y,180,30);
    add(cmbType);

    y+=45;
    add(lbl("Account No",30,y));
    txtAcc.setBounds(150,y,180,30);
    add(txtAcc);

    y+=40;
    add(lbl("Account Name",30,y));
    txtName.setBounds(150,y,180,30);
    add(txtName);

    y+=40;
    add(lbl("Amount",30,y));
    txtAmt.setBounds(150,y,180,30);
    add(txtAmt);

    y+=40;
    add(lbl("Email Receipt To",30,y));
    txtEmail.setBounds(150,y,180,30);
    add(txtEmail);

    btnPay.setBounds(115,y+55,150,40);
    btnPay.setBackground(new Color(0,128,128));
    btnPay.setForeground(Color.WHITE);
    btnPay.setFocusPainted(false);
    add(btnPay);

    btnPay.addActionListener(e->pay());
}


    JLabel lbl(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,120,25);
        return l;
    }

    void pay(){
        double amt;
        try{
            amt = Double.parseDouble(txtAmt.getText());
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid amount");
            return;
        }

        if(UserDAO.getBalance(user.id) < amt){
            JOptionPane.showMessageDialog(this,"Insufficient balance");
            return;
        }

        String ref = TransactionDAO.payBill(
            user.id,
            cmbType.getSelectedItem().toString(),
            txtAcc.getText(),
            txtName.getText(),
            amt,
            txtEmail.getText()
        );

        if(ref == null){
            JOptionPane.showMessageDialog(this,"Payment failed.");
            return;
        }
UserDAO.recomputeBalance(user.id);
        JOptionPane.showMessageDialog(this,
            "Bill payment successful!\nReference No:\n"+ref
        );
        dispose();
    }
}
