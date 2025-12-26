package ui.user;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;
import ui.auth.LoginForm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import config.DBConnection;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class UserDashboard extends JFrame {
    java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");
    User user;
    JTable tblTrans = new JTable();

    Color teal = new Color(0,128,128);
    Color gold = new Color(212,175,55);

    JLabel lblBalance = new JLabel();
  

    public UserDashboard(User u){
        this.user = u;

            String status = UserDAO.getStatusById(user.id);
    if(!"APPROVED".equals(status)){
        JOptionPane.showMessageDialog(this,
            "Your account has been " + status + ". Please contact admin.");
        dispose();
        new LoginForm().setVisible(true);
        return;
    }


        setTitle("WalletWise QA - User Dashboard");
        setSize(500,650);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245,248,250));

        // HEADER
        JPanel header = new JPanel(null);
        header.setBackground(teal);
        header.setBounds(0,0,500,90);
        add(header);

        JLabel lblWelcome = new JLabel("Welcome back, " + u.fullname);
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Segoe UI",Font.BOLD,16));
        lblWelcome.setBounds(20,15,300,25);
        header.add(lblWelcome);





        JLabel lblTag = new JLabel("Spend wisely. Save smarter.");
        lblTag.setForeground(Color.WHITE);
        lblTag.setFont(new Font("Segoe UI",Font.ITALIC,12));
        lblTag.setBounds(20,40,300,20);
        header.add(lblTag);

        // BALANCE CARD
        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBounds(20,100,460,80);
        card.setBorder(BorderFactory.createLineBorder(gold,2));
        add(card);

        card.add(new JLabel("AVAILABLE BALANCE")).setBounds(20,10,200,20);

    double bal = UserDAO.getBalance(user.id);
    user.balance = bal;
lblBalance.setText("₱ " + df.format(bal));
        lblBalance.setFont(new Font("Segoe UI",Font.BOLD,22));
        lblBalance.setBounds(20,35,300,30);
        card.add(lblBalance);

        JLabel lblAcc = new JLabel("Account No: " + u.phone);
        lblAcc.setBounds(250,35,200,25);
        card.add(lblAcc);

        // PROFILE INFO
        JPanel profile = new JPanel(null);
        profile.setBackground(Color.WHITE);
        profile.setBounds(20,200,460,100);
        profile.setBorder(BorderFactory.createTitledBorder("PROFILE INFORMATION"));
        add(profile);

        profile.add(new JLabel("Name: " + u.fullname)).setBounds(20,25,300,20);
        profile.add(new JLabel("Mobile: " + u.phone)).setBounds(20,50,300,20);
        profile.add(new JLabel("Email: " + u.email)).setBounds(20,75,300,20);

       
        // TRANSACTIONS
        JScrollPane sp = new JScrollPane(tblTrans);
        sp.setBounds(20,320,460,200);
        sp.setBorder(BorderFactory.createTitledBorder("RECENT TRANSACTIONS"));
        add(sp);

        loadTransactions();

        // NAVIGATION BAR
        JPanel nav = new JPanel(new GridLayout(1,7));
       nav.setBounds(0,550,500,80);
nav.setBorder(BorderFactory.createMatteBorder(1,0,0,0,new Color(220,220,220)));
        nav.setBackground(Color.WHITE);
        add(nav);

       JButton btnHome = new JButton("Home", loadIcon("home.png"));
JButton btnDep  = new JButton("Deposit", loadIcon("deposit.png"));
JButton btnSend = new JButton("Send", loadIcon("send.png"));
JButton btnHist  = new JButton("History", loadIcon("transaction.png"));
JButton btnPay  = new JButton("Pay Bill", loadIcon("paybill.png"));
JButton btnSet  = new JButton("Settings", loadIcon("settings.png"));
JButton btnOut  = new JButton("Logout", loadIcon("logout.png"));

        nav.add(btnHome);
        nav.add(btnDep);
        nav.add(btnSend);
        nav.add(btnHist);
        nav.add(btnPay);
        nav.add(btnSet);
        nav.add(btnOut);
        // lahat ng buttons
btnHome.setHorizontalTextPosition(SwingConstants.CENTER);
btnDep.setHorizontalTextPosition(SwingConstants.CENTER);
btnSend.setHorizontalTextPosition(SwingConstants.CENTER);
btnHist.setHorizontalTextPosition(SwingConstants.CENTER);
btnPay.setHorizontalTextPosition(SwingConstants.CENTER);
btnSet.setHorizontalTextPosition(SwingConstants.CENTER);
 JButton[] buttons = {btnHome, btnDep, btnSend, btnHist, btnPay, btnSet, btnOut};

for(JButton b : buttons){
    b.setVerticalTextPosition(SwingConstants.BOTTOM);
    b.setHorizontalTextPosition(SwingConstants.CENTER);
    b.setFocusPainted(false);
    b.setBackground(Color.WHITE);
    b.setBorderPainted(false);
      b.setMargin(new Insets(5,5,8,5)); // top,left,bottom,right
}
 btnDep.addActionListener(e->{
    new DepositForm(this, user).setVisible(true);
    refreshDashboard();
});

        btnOut.addActionListener(e->{
            dispose();
            new LoginForm().setVisible(true);
        });

        btnSend.addActionListener(e->{
    new SendForm(this, user).setVisible(true);
    refreshDashboard();
});
btnHist.addActionListener(e-> new HistoryForm(this,user).setVisible(true));

btnPay.addActionListener(e->{
    new PayBillForm(this,user).setVisible(true);
    refreshDashboard();
});
btnSet.addActionListener(e->{
    new ChangePasswordForm(this,user).setVisible(true);
});

    }

void refreshDashboard(){
    double bal = UserDAO.getBalance(user.id);
    user.balance = bal;
    lblBalance.setText("₱ " + df.format(bal));
    loadTransactions();
}

void loadTransactions(){
    DefaultTableModel m = new DefaultTableModel();
    m.addColumn("Date");
    m.addColumn("Details");
    m.addColumn("Amount");
    m.addColumn("Reference");

    try{
        ResultSet rs = TransactionDAO.getRecentTransactions(user.id);
        while(rs.next()){
            m.addRow(new Object[]{
                rs.getTimestamp("date"),
                rs.getString("type"),
                rs.getDouble("amount"),
                rs.getString("reference_no")
            });
        }
    }catch(Exception e){e.printStackTrace();}
    tblTrans.setModel(m);

    tblTrans.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer(){
    public Component getTableCellRendererComponent(JTable table,Object value,
            boolean isSelected,boolean hasFocus,int row,int column){

        if(column==2 && value instanceof Number){
            value = df.format(value);
        }
        return super.getTableCellRendererComponent(table,value,isSelected,hasFocus,row,column);
    }
});





    for(java.awt.event.MouseListener ml : tblTrans.getMouseListeners()){
    tblTrans.removeMouseListener(ml);
}

tblTrans.addMouseListener(new java.awt.event.MouseAdapter(){
    public void mousePressed(java.awt.event.MouseEvent e){
        int row = tblTrans.rowAtPoint(e.getPoint());
        if(row >= 0){
            tblTrans.setRowSelectionInterval(row, row);

            new TransactionDetails(
                UserDashboard.this,
                tblTrans.getValueAt(row,1).toString(),
                tblTrans.getValueAt(row,1).toString(),
                Double.parseDouble(tblTrans.getValueAt(row,2).toString()),
                tblTrans.getValueAt(row,3).toString(),
                tblTrans.getValueAt(row,0).toString()
            ).setVisible(true);
        }
    }
});


}


    private ImageIcon loadIcon(String name){
    try{
        java.net.URL url = getClass().getResource("/icons/" + name);
        if(url == null) return new ImageIcon();
        Image img = new ImageIcon(url).getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }catch(Exception e){
        return new ImageIcon();
    }
}
public static int getUserIdByPhone(String phone){
    try{
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT id FROM users WHERE phone=?"
        );
        ps.setString(1, phone);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) return rs.getInt("id");
    }catch(Exception e){e.printStackTrace();}
    return -1;
}


}
