package ui.user;

import javax.swing.*;
import java.awt.*;

public class TransactionDetails extends JDialog {

    public TransactionDetails(JFrame parent, String type, String recipient, double amount, String ref, String date){
        super(parent,"Transaction Details",true);
        setSize(320,300);
        setLayout(null);
        setLocationRelativeTo(parent);

        ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
        Image img = icon.getImage().getScaledInstance(100,70,Image.SCALE_SMOOTH); // 🔹 mas malaking logo
        JLabel logo = new JLabel(new ImageIcon(img));
        logo.setBounds(110,10,100,70);
        add(logo);

        JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER); // 🔹 tagline
        tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
        tagline.setForeground(new Color(0,128,128));
        tagline.setBounds(20,80,280,20);
        add(tagline);

        JLabel lblType = new JLabel(type, SwingConstants.CENTER);
        lblType.setFont(new Font("Segoe UI",Font.BOLD,14));
        lblType.setBounds(20,105,280,20);
        add(lblType);

        add(label("Recipient:",20,135));
        add(label(recipient,130,135));

        add(label("Amount:",20,165));
        add(label("₱ "+amount,130,165));

        add(label("Reference:",20,195));
        add(label(ref,130,195));

        add(label("Date:",20,225));
        add(label(date,130,225));
    }

    JLabel label(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,160,20);
        return l;
    }
}
