package ui.user;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class DepositForm extends JDialog {

    User user;
    JTextField txtAmount = new JTextField();
    JButton btnDeposit = new JButton("DEPOSIT");

    Color teal = new Color(0,128,128);

   public DepositForm(JFrame parent, User u){
    super(parent, "Deposit - WalletWise", true);
    this.user = u;

    if(!"APPROVED".equals(UserDAO.getStatusById(user.id))){
        JOptionPane.showMessageDialog(this,
            "Your account is currently " + UserDAO.getStatusById(user.id));
        dispose();
        return;
    }

    setSize(360,340);
    setLocationRelativeTo(parent);
    setLayout(null);

    // LOGO
    ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
    Image img = icon.getImage().getScaledInstance(110,80,Image.SCALE_SMOOTH);
    JLabel lblLogo = new JLabel(new ImageIcon(img));
    lblLogo.setBounds(125,10,110,80);
    add(lblLogo);

    // TAGLINE
    JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER);
    tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
    tagline.setForeground(new Color(0,128,128));
    tagline.setBounds(30,90,300,20);
    add(tagline);

    JLabel lbl = new JLabel("Enter Deposit Amount");
    lbl.setBounds(40,125,200,25);
    add(lbl);

    txtAmount.setBounds(40,150,260,30);
    add(txtAmount);

    btnDeposit.setBounds(105,205,150,40);
    btnDeposit.setBackground(teal);
    btnDeposit.setForeground(Color.WHITE);
    btnDeposit.setFocusPainted(false);
    add(btnDeposit);

    btnDeposit.addActionListener(e->deposit());
    txtAmount.addActionListener(e->deposit());
}


    void deposit(){
    double amt;

    try{
        amt = Double.parseDouble(txtAmount.getText());
    }catch(Exception e){
        JOptionPane.showMessageDialog(this,"Invalid amount");
        return;
    }

    if(amt <= 0){
        JOptionPane.showMessageDialog(this,"Amount must be greater than 0");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Confirm deposit of ₱" + amt + " ?",
        "Confirm Deposit",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if(confirm != JOptionPane.YES_OPTION) return;

 String ref = TransactionDAO.addTransaction(user.id,"Deposit",amt);

if(ref == null){
    JOptionPane.showMessageDialog(this,"Deposit failed. Please try again.");
    return;
}
UserDAO.recomputeBalance(user.id);
    JOptionPane.showMessageDialog(this,
        "Deposit Successful!\n\nReference No:\n" + ref,
        "Success",
        JOptionPane.INFORMATION_MESSAGE
    );

    ((UserDashboard)getParent()).refreshDashboard();
dispose();
}

}
