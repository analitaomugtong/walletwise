package ui.user;

import dao.TransactionDAO;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class HistoryForm extends JDialog {
    java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");

    JTable tbl = new JTable();
    JComboBox<String> cmb = new JComboBox<>(new String[]{"All","Deposit","Sent","Received","Pay"});
    User user;

    public HistoryForm(JFrame parent, User u){
        super(parent,"Transaction History",true);
        this.user=u;

        setSize(500,550);
        setLayout(null);
        setLocationRelativeTo(parent);

        // LOGO
        ImageIcon icon = new ImageIcon(getClass().getResource("/icons/walletwise.png"));
        Image img = icon.getImage().getScaledInstance(100,70,Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));
        logo.setBounds(200,10,100,70);
        add(logo);

        // TAGLINE
        JLabel tagline = new JLabel("Spend wisely. Save smarter.", SwingConstants.CENTER);
        tagline.setFont(new Font("Segoe UI",Font.ITALIC,11));
        tagline.setForeground(new Color(0,128,128));
        tagline.setBounds(120,80,260,20);
        add(tagline);

        cmb.setBounds(30,110,150,30);
        add(cmb);
        cmb.addActionListener(e->load());

        JScrollPane sp = new JScrollPane(tbl);
        sp.setBounds(20,150,450,350);
        add(sp);

        tbl.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                int r = tbl.getSelectedRow();
                if(r>=0){
                    new TransactionDetails(
                        (JFrame)parent,
                        tbl.getValueAt(r,1).toString(),
                        tbl.getValueAt(r,1).toString(),
                        Double.parseDouble(tbl.getValueAt(r,2).toString()),
                        tbl.getValueAt(r,3).toString(),
                        tbl.getValueAt(r,0).toString()
                    ).setVisible(true);
                }
            }
        });

        class TxnColorRenderer extends DefaultTableCellRenderer {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {

                Component c = super.getTableCellRendererComponent(
                        table,value,isSelected,hasFocus,row,col);

                String type = table.getValueAt(row,1).toString().toLowerCase();

                if(type.contains("deposit")){
                    c.setForeground(new Color(0,150,0));
                }
                else if(type.contains("sent")){
                    c.setForeground(Color.RED);
                }
                else if(type.contains("pay")){
                    c.setForeground(new Color(0,102,204));
                }
                else{
                    c.setForeground(Color.BLACK);
                }

                if(isSelected){
                    c.setForeground(Color.WHITE);
                    c.setBackground(new Color(0,128,128));
                }else{
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        }

        load();
        TxnColorRenderer r = new TxnColorRenderer();
        for(int i=0;i<tbl.getColumnCount();i++){
            tbl.getColumnModel().getColumn(i).setCellRenderer(r);
        }
    }

    void load(){
        DefaultTableModel m = new DefaultTableModel();
        m.addColumn("Date");
        m.addColumn("Details");
        m.addColumn("Amount");
        m.addColumn("Reference");

        try{
            ResultSet rs = TransactionDAO.getUserTransactions(user.id, cmb.getSelectedItem().toString());
            while(rs.next()){
                m.addRow(new Object[]{
                    rs.getTimestamp("date"),
                    rs.getString("type"),
                   df.format(rs.getDouble("amount")),
                    rs.getString("reference_no")
                });
            }
        }catch(Exception e){e.printStackTrace();}
        tbl.setModel(m);
    }
}
