package dao;

import config.DBConnection;
import java.sql.*;

public class TransactionDAO {

    /* ==========================================================
       ADD SIMPLE TRANSACTION (DEPOSIT / PAYBILL)
       ========================================================== */
    public static String addTransaction(int userId, String type, double amount){

        String ref = "WW-" + System.currentTimeMillis();

        if(!"APPROVED".equals(UserDAO.getStatusById(userId)))
            return null;

        try(Connection con = DBConnection.getConnection()){
            con.setAutoCommit(false);

            // FIX: UPDATE BALANCE
            PreparedStatement upd = con.prepareStatement(
                "UPDATE users SET balance = balance + ? WHERE id=?"
            );
            upd.setDouble(1,amount);
            upd.setInt(2,userId);
            upd.executeUpdate();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO transactions(user_id,type,amount,reference_no,date) VALUES(?,?,?,?,NOW())"
            );
            ps.setInt(1,userId);
            ps.setString(2,type);
            ps.setDouble(3,amount);
            ps.setString(4,ref);
            ps.executeUpdate();

            con.commit();
            return ref;

        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }

    /* ==========================================================
       SEND MONEY — FULL DB TRANSACTION (SENDER + RECEIVER)
       ========================================================== */
   public static String sendMoney(int senderId, String channel, String recipientPhone, double amount){

    String ref = "WW-" + System.currentTimeMillis();

    try(Connection con = DBConnection.getConnection()){
        con.setAutoCommit(false);

        // ---------- CHECK SENDER STATUS ----------
        PreparedStatement psStatusSender = con.prepareStatement(
            "SELECT status, phone FROM users WHERE id=?"
        );
        psStatusSender.setInt(1, senderId);
        ResultSet rsSender = psStatusSender.executeQuery();

        if(!rsSender.next() || !"APPROVED".equals(rsSender.getString("status"))){
            con.rollback();
            return null;
        }

        String senderPhone = rsSender.getString("phone");

        // ---------- GET RECEIVER ----------
        PreparedStatement psReceiver = con.prepareStatement(
            "SELECT id, status FROM users WHERE phone=? OR account_number=?"
        );
        psReceiver.setString(1, recipientPhone);
        psReceiver.setString(2, recipientPhone);
        ResultSet rsReceiver = psReceiver.executeQuery();

        if(!rsReceiver.next() || !"APPROVED".equals(rsReceiver.getString("status"))){
            con.rollback();
            return null;
        }

        int receiverId = rsReceiver.getInt("id");

        // ---------- DEDUCT SENDER ----------
        PreparedStatement deduct = con.prepareStatement(
            "UPDATE users SET balance = balance - ? WHERE id=? AND balance >= ?"
        );
        deduct.setDouble(1, amount);
        deduct.setInt(2, senderId);
        deduct.setDouble(3, amount);

        if(deduct.executeUpdate() == 0){
            con.rollback();
            return null;
        }

        // ---------- ADD RECEIVER ----------
        PreparedStatement add = con.prepareStatement(
            "UPDATE users SET balance = balance + ? WHERE id=?"
        );
        add.setDouble(1, amount);
        add.setInt(2, receiverId);
        add.executeUpdate();

        // ---------- TRANSACTION RECORD SENDER ----------
        PreparedStatement ps1 = con.prepareStatement(
            "INSERT INTO transactions(user_id,type,amount,recipient,channel,reference_no,date) " +
            "VALUES(?,?,?,?,?,?,NOW())"
        );
        ps1.setInt(1, senderId);
        ps1.setString(2, "Sent to " + recipientPhone);
        ps1.setDouble(3, -amount);
        ps1.setString(4, recipientPhone);
        ps1.setString(5, channel);
        ps1.setString(6, ref);
        ps1.executeUpdate();

        // ---------- TRANSACTION RECORD RECEIVER ----------
        PreparedStatement ps2 = con.prepareStatement(
            "INSERT INTO transactions(user_id,type,amount,recipient,channel,reference_no,date) " +
            "VALUES(?,?,?,?,?,?,NOW())"
        );
        ps2.setInt(1, receiverId);
        ps2.setString(2, "Received from " + senderPhone);
        ps2.setDouble(3, amount);
        ps2.setString(4, senderPhone);
        ps2.setString(5, channel);
        ps2.setString(6, ref);
        ps2.executeUpdate();

        con.commit();
        return ref;

    }catch(Exception e){
        e.printStackTrace();
    }
    return null;
}

    /* ==========================================================
       USER DASHBOARD (RECENT 5 TRANSACTIONS)
       ========================================================== */
    public static ResultSet getRecentTransactions(int userId){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM transactions WHERE user_id=? ORDER BY date DESC LIMIT 5"
            );
            ps.setInt(1,userId);
            return ps.executeQuery();
        }catch(Exception e){ throw new RuntimeException(e); }
    }

    /* ==========================================================
       USER HISTORY WITH FILTER
       ========================================================== */
    public static ResultSet getUserTransactions(int userId, String filter){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps;

            if(filter.equals("All")){
                ps = con.prepareStatement(
                    "SELECT * FROM transactions WHERE user_id=? ORDER BY date DESC"
                );
                ps.setInt(1,userId);
            }else{
                ps = con.prepareStatement(
                    "SELECT * FROM transactions WHERE user_id=? AND type LIKE ? ORDER BY date DESC"
                );
                ps.setInt(1,userId);
                ps.setString(2, filter + "%");
            }
            return ps.executeQuery();
        }catch(Exception e){ throw new RuntimeException(e); }
    }

    /* ==========================================================
       ADMIN TRANSACTIONS
       ========================================================== */
    public static ResultSet getAdminTransactions(String filter){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps;

            if(filter.equals("All")){
                ps = con.prepareStatement(
                    "SELECT u.fullname, t.type, t.amount, t.reference_no, t.date " +
                    "FROM transactions t JOIN users u ON t.user_id=u.id ORDER BY t.date DESC"
                );
            }else{
                ps = con.prepareStatement(
                    "SELECT u.fullname, t.type, t.amount, t.reference_no, t.date " +
                    "FROM transactions t JOIN users u ON t.user_id=u.id WHERE t.type LIKE ? ORDER BY t.date DESC"
                );
                ps.setString(1, filter + "%");
            }
            return ps.executeQuery();
        }catch(Exception e){ throw new RuntimeException(e); }
    }

    public static ResultSet getAdminUserTransactions(int userId, String filter){
        try{
            Connection con = DBConnection.getConnection();
            String sql =
                "SELECT u.fullname, t.type, t.amount, t.reference_no, t.date " +
                "FROM transactions t JOIN users u ON t.user_id=u.id WHERE t.user_id=?";

            if(!filter.equals("All")) sql += " AND t.type LIKE ?";
            sql += " ORDER BY t.date DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,userId);
            if(!filter.equals("All")) ps.setString(2, filter + "%");

            return ps.executeQuery();
        }catch(Exception e){ throw new RuntimeException(e); }
    }

    public static ResultSet searchAdminTransactions(String keyword, String filter){
        try{
            Connection con = DBConnection.getConnection();
            String sql =
                "SELECT u.fullname, t.type, t.amount, t.reference_no, t.date " +
                "FROM transactions t JOIN users u ON t.user_id=u.id WHERE u.fullname LIKE ?";

            if(!filter.equals("All")) sql += " AND t.type LIKE ?";
            sql += " ORDER BY t.date DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,"%"+keyword+"%");
            if(!filter.equals("All")) ps.setString(2, filter + "%");

            return ps.executeQuery();
        }catch(Exception e){ throw new RuntimeException(e); }
    }

    public static String payBill(int userId, String billType, String accNo,
                                 String accName, double amt, String email){

        try{
            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false);

            if(!UserDAO.deductBalance(userId, amt)){
                con.rollback(); return null;
            }

            String ref = "WW-" + System.currentTimeMillis();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO transactions(user_id,type,amount,reference_no,bill_type,bill_account,bill_name,receipt_email) " +
                "VALUES(?,?,?,?,?,?,?,?)"
            );

            ps.setInt(1,userId);
            ps.setString(2,"Pay Bill - " + billType);
            ps.setDouble(3,amt);
            ps.setString(4,ref);
            ps.setString(5,billType);
            ps.setString(6,accNo);
            ps.setString(7,accName);
            ps.setString(8,email);
            ps.executeUpdate();

            con.commit();
            return ref;

        }catch(Exception e){ e.printStackTrace(); }
        return null;
    }

    
}
