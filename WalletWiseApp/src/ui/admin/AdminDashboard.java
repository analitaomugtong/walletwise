package ui.admin;

import dao.TransactionDAO;
import dao.UserDAO;
import model.User;
import ui.auth.LoginForm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.ResultSet;

public class AdminDashboard extends JFrame {

    JTable tblUsers = new JTable();
    JTable tblTrans = new JTable();
    JTextField txtSearch = new JTextField();
    JComboBox<String> cmbFilter = new JComboBox<>(new String[]{"All","Deposit","Sent","Received","Pay"});

    JButton btnApprove = new JButton("APPROVE");
    JButton btnFreeze  = new JButton("FREEZE");
    JButton btnClose   = new JButton("CLOSE");
    JButton btnLogout  = new JButton("LOG OUT");

    Color teal = new Color(0,128,128);
    Color gold = new Color(212,175,55);

    DefaultTableModel userModel;
    TableRowSorter<DefaultTableModel> sorter;
    TableRowSorter<DefaultTableModel> transSorter;

    int adminId;

    public AdminDashboard(User admin){

        this.adminId = admin.getId();

        setTitle("WalletWise - Admin Panel");
        setSize(1000,600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        JPanel header = new JPanel(null);
        header.setBackground(teal);
        header.setBounds(0,0,1000,50);
        add(header);

        JLabel lbl = new JLabel("ADMIN DASHBOARD");
        lbl.setForeground(gold);
        lbl.setFont(new Font("Segoe UI",Font.BOLD,16));
        lbl.setBounds(20,10,300,30);
        header.add(lbl);

        btnLogout.setBounds(880,8,100,30);
        btnLogout.setBackground(gold);
        btnLogout.setFocusPainted(false);
        header.add(btnLogout);
        btnLogout.addActionListener(e->{
            dispose();
            new LoginForm().setVisible(true);
        });

        txtSearch.setBounds(20,70,450,35);
        txtSearch.setBorder(BorderFactory.createTitledBorder("Search user or transaction"));
        add(txtSearch);

        JScrollPane spUsers = new JScrollPane(tblUsers);
        spUsers.setBounds(20,110,450,360);
        add(spUsers);

        JLabel lblTrans = new JLabel("TRANSACTION HISTORY");
        lblTrans.setFont(new Font("Segoe UI",Font.BOLD,14));
        lblTrans.setBounds(500,60,300,25);
        add(lblTrans);

        cmbFilter.setBounds(500,90,200,30);
        add(cmbFilter);

        JScrollPane spTrans = new JScrollPane(tblTrans);
        spTrans.setBounds(500,130,470,340);
        add(spTrans);

        btnApprove.setBounds(20,490,130,35);
        btnFreeze.setBounds(170,490,130,35);
        btnClose.setBounds(320,490,130,35);

        btnApprove.setBackground(teal);
        btnApprove.setForeground(Color.WHITE);
        btnFreeze.setBackground(new Color(255,140,0));
        btnFreeze.setForeground(Color.WHITE);
        btnClose.setBackground(Color.RED);
        btnClose.setForeground(Color.WHITE);

        add(btnApprove);
        add(btnFreeze);
        add(btnClose);

                JButton btnRefresh = new JButton("REFRESH");
btnRefresh.setBounds(840, 490, 120, 35);
btnRefresh.setBackground(new Color(0,128,128));
btnRefresh.setForeground(Color.WHITE);
add(btnRefresh);

        btnApprove.addActionListener(e->updateStatus("APPROVED"));
        btnFreeze.addActionListener(e->updateStatus("FROZEN"));
        btnClose.addActionListener(e->updateStatus("CLOSED"));
        btnRefresh.addActionListener(e -> refreshAdmin());




        cmbFilter.addActionListener(e->loadAllTransactions());

       txtSearch.addKeyListener(new java.awt.event.KeyAdapter(){
    public void keyReleased(java.awt.event.KeyEvent e){

        String key = txtSearch.getText().trim().toLowerCase();

        sorter.setRowFilter(null);
        if(transSorter != null) transSorter.setRowFilter(null);

        if(key.isEmpty()) return;

        boolean isTxn = key.contains("sent") || key.contains("received")
                     || key.contains("pay") || key.contains("deposit");

        if(isTxn){
            if(transSorter != null)
                transSorter.setRowFilter(RowFilter.regexFilter("(?i)"+key,1)); // DETAILS
        }else{
            sorter.setRowFilter(RowFilter.regexFilter("(?i)"+key));     // USERS NAME
            if(transSorter != null)
                transSorter.setRowFilter(RowFilter.regexFilter("(?i)"+key,0)); // USER COLUMN
        }
    }
});

        tblUsers.getSelectionModel().addListSelectionListener(e -> restrictButtons());
 tblUsers.addMouseListener(new java.awt.event.MouseAdapter(){
    public void mouseClicked(java.awt.event.MouseEvent e){
        checkReopen();
    }
});

        loadUsers();
        loadAllTransactions();
    }

   void restrictButtons(){
    int row = tblUsers.getSelectedRow();
    if(row < 0){
        btnApprove.setEnabled(false);
        btnFreeze.setEnabled(false);
        btnClose.setEnabled(false);
        return;
    }

    int id = Integer.parseInt(tblUsers.getValueAt(row,0).toString());
    String status = tblUsers.getValueAt(row,3).toString();

    // admin cannot be modified
    if(id == adminId){
        btnApprove.setEnabled(false);
        btnFreeze.setEnabled(false);
        btnClose.setEnabled(false);
        return;
    }

    switch(status){
        case "PENDING":
            btnApprove.setEnabled(true);
            btnFreeze.setEnabled(false);
            btnClose.setEnabled(true);
            break;

        case "APPROVED":
            btnApprove.setEnabled(false);
            btnFreeze.setEnabled(true);
            btnClose.setEnabled(true);
            break;

        case "FROZEN":
            btnApprove.setEnabled(true);   // allow re-activate
            btnFreeze.setEnabled(false);
            btnClose.setEnabled(true);
            break;

        case "CLOSED":
            btnApprove.setEnabled(true);   // allow re-open
            btnFreeze.setEnabled(false);
            btnClose.setEnabled(false);
            break;
    }
}

   void updateStatus(String newStatus){
    int row = tblUsers.getSelectedRow();
    if(row < 0) return;

    int id = Integer.parseInt(tblUsers.getValueAt(row,0).toString());
    String current = tblUsers.getValueAt(row,3).toString();

    if(id == adminId){
        JOptionPane.showMessageDialog(this,"You cannot modify your own admin account.");
        return;
    }

    if(current.equals(newStatus)){
        JOptionPane.showMessageDialog(this,"Account already " + newStatus);
        return;
    }

    if(current.equals("CLOSED") && !newStatus.equals("APPROVED")){
        JOptionPane.showMessageDialog(this,"Closed accounts can only be re-opened.");
        return;
    }

    UserDAO.updateStatus(id,newStatus);
    JOptionPane.showMessageDialog(this,"Status updated to " + newStatus);
    loadUsers();
}


    void loadUsers(){
        userModel = new DefaultTableModel();
        userModel.addColumn("ID");
        userModel.addColumn("Name");
        userModel.addColumn("Account No");
        userModel.addColumn("Status");
        userModel.addColumn("Balance");

        try{
            ResultSet rs = UserDAO.getAllUsersFull();
            while(rs.next()){
                userModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("fullname"),
                        rs.getString("phone"),
                        rs.getString("status"),
                        rs.getDouble("balance")
                });
            }
        }catch(Exception e){e.printStackTrace();}

        tblUsers.setModel(userModel);
        sorter = new TableRowSorter<>(userModel);
        tblUsers.setRowSorter(sorter);
        restrictButtons();
    }

    java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");
    void loadAllTransactions(){
        DefaultTableModel m = new DefaultTableModel();
        m.addColumn("User");
        m.addColumn("Details");
        m.addColumn("Amount");
        m.addColumn("Reference");
        m.addColumn("Date");

        try{
            ResultSet rs = TransactionDAO.getAdminTransactions(cmbFilter.getSelectedItem().toString());
            while(rs.next()){
                m.addRow(new Object[]{
                        rs.getString("fullname"),
                        rs.getString("type"),
                        df.format(rs.getDouble("amount")),
                        rs.getString("reference_no"),
                        rs.getTimestamp("date")
                });
            }
        }catch(Exception e){e.printStackTrace();}

        tblTrans.setModel(m);
        transSorter = new TableRowSorter<>(m);
        tblTrans.setRowSorter(transSorter);
for(java.awt.event.MouseListener ml : tblTrans.getMouseListeners()){
    tblTrans.removeMouseListener(ml);
}

tblTrans.addMouseListener(new java.awt.event.MouseAdapter(){
    public void mousePressed(java.awt.event.MouseEvent e){
        int row = tblTrans.rowAtPoint(e.getPoint());
        if(row >= 0){
            tblTrans.setRowSelectionInterval(row,row);
            showTransactionDetails(row);
        }
    }
});
    }
    void refreshAdmin(){
    loadUsers();         // existing method mo
    loadAllTransactions();  // existing method mo
}
void showTransactionDetails(int r){
      

        JDialog dlg = new JDialog(this,"Transaction Details",true);
        dlg.setSize(420,320);
        dlg.setLayout(null);
        dlg.setLocationRelativeTo(this);

        ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
        Image img = icon.getImage().getScaledInstance(90,60,Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));
        logo.setBounds(165,10,90,60);
        dlg.add(logo);

        JLabel title = new JLabel(tblTrans.getValueAt(r,1).toString(),SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,15));
        title.setBounds(20,80,380,25);
        dlg.add(title);

        addRow(dlg,"User:",tblTrans.getValueAt(r,0).toString(),110);
        addRow(dlg,"Amount:","₱ "+tblTrans.getValueAt(r,2),140);
        addRow(dlg,"Reference:",tblTrans.getValueAt(r,3).toString(),170);
        addRow(dlg,"Date:",tblTrans.getValueAt(r,4).toString(),200);

        dlg.setVisible(true);
    }

    void addRow(JDialog dlg,String lbl,String val,int y){
        JLabel l1 = new JLabel(lbl);
        l1.setBounds(40,y,100,25);
        dlg.add(l1);

        JLabel l2 = new JLabel(val);
        l2.setBounds(150,y,220,25);
        dlg.add(l2);
    }

    void checkReopen(){
    int row = tblUsers.getSelectedRow();
    if(row < 0) return;

    int id = Integer.parseInt(tblUsers.getValueAt(row,0).toString());
    String status = tblUsers.getValueAt(row,3).toString();

    if(id == adminId) return;

    if("CLOSED".equals(status)){
        int opt = JOptionPane.showConfirmDialog(
            this,
            "This account is CLOSED.\nDo you want to re-open this account?",
            "Re-open Account",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if(opt == JOptionPane.YES_OPTION){
            UserDAO.updateStatus(id,"APPROVED");
            JOptionPane.showMessageDialog(this,"Account successfully re-opened.");
            loadUsers();
        }
    }
    
    
}

}
