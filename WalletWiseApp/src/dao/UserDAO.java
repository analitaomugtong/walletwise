package dao;

import config.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // LOGIN (email OR phone, only APPROVED)
    public static User login(String value, String password){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
              "SELECT * FROM users WHERE (email=? OR phone=?) AND password=? AND status='APPROVED'"
            );
            ps.setString(1,value);
            ps.setString(2,value);
            ps.setString(3,password);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                User u = new User();
                u.id = rs.getInt("id");
                u.fullname = rs.getString("fullname");
                u.email = rs.getString("email");
                u.phone = rs.getString("phone");
                u.role = rs.getString("role");
                u.balance = rs.getDouble("balance");
                return u;
            }
        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    // REGISTER (PENDING STATUS)
    public static boolean register(String fullname, String email, String phone, String password){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(fullname,email,phone,password,role,status,balance) " +
                "VALUES(?,?,?,?, 'USER','PENDING',0)"
            );
            ps.setString(1,fullname);
            ps.setString(2,email);
            ps.setString(3,phone);
            ps.setString(4,password);
            ps.executeUpdate();
            return true;
        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    // RESET PASSWORD
    public static boolean resetPassword(String value, String newPass){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET password=? WHERE email=? OR phone=?"
            );
            ps.setString(1,newPass);
            ps.setString(2,value);
            ps.setString(3,value);
            return ps.executeUpdate() > 0;
        }catch(Exception e){e.printStackTrace();}
        return false;
    }

    // UPDATE BALANCE
    public static void updateBalance(int userId, double amount){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET balance = balance + ? WHERE id=?"
            );
            ps.setDouble(1,amount);
            ps.setInt(2,userId);
            ps.executeUpdate();
        }catch(Exception e){e.printStackTrace();}
    }

    // GET CURRENT BALANCE
    public static double getBalance(int id){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT balance FROM users WHERE id=?"
            );
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return rs.getDouble("balance");
        }catch(Exception e){e.printStackTrace();}
        return 0;
    }

    // ADMIN USERS LIST
    public static ResultSet getAllUsersFull(){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users");
            return ps.executeQuery();
        }catch(Exception e){e.printStackTrace();}
        return null;
    }

    // DEDUCT BALANCE SAFE
    public static boolean deductBalance(int userId, double amount){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET balance = balance - ? WHERE id=? AND balance >= ?"
            );
            ps.setDouble(1,amount);
            ps.setInt(2,userId);
            ps.setDouble(3,amount);
            return ps.executeUpdate() > 0;
        }catch(Exception e){e.printStackTrace();}
        return false;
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
        }catch(Exception e){ e.printStackTrace(); }
        return -1;
    }

    public static String getPhoneById(int id){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT phone FROM users WHERE id=?"
            );
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return rs.getString("phone");
        }catch(Exception e){ e.printStackTrace(); }
        return "";
    }

    // ===== STATUS HANDLING =====

    public static String getStatusById(int id){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT status FROM users WHERE id=?"
            );
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) return rs.getString("status");
        }catch(Exception e){ e.printStackTrace(); }
        return "";
    }

    public static void approveUser(int id){
        updateStatus(id,"APPROVED");
    }

    public static void freezeUser(int id){
        updateStatus(id,"FROZEN");
    }

    public static void closeUser(int id){
        updateStatus(id,"CLOSED");
    }

    // SINGLE SOURCE OF TRUTH
    public static void updateStatus(int id, String status){
        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET status=? WHERE id=?"
            );
            ps.setString(1,status);
            ps.setInt(2,id);
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace(); }
    }
    public static boolean changePassword(int userId, String oldPass, String newPass){
    try{
        Connection con = DBConnection.getConnection();

        PreparedStatement check = con.prepareStatement(
            "SELECT id FROM users WHERE id=? AND password=?"
        );
        check.setInt(1,userId);
        check.setString(2,oldPass);
        ResultSet rs = check.executeQuery();

        if(!rs.next()) return false;

        PreparedStatement ps = con.prepareStatement(
            "UPDATE users SET password=? WHERE id=?"
        );
        ps.setString(1,newPass);
        ps.setInt(2,userId);
        ps.executeUpdate();
        return true;

    }catch(Exception e){ e.printStackTrace(); }
    return false;
}
public static int getUserIdByAccount(String acc){
    try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT id FROM users WHERE account_number=?")){

        ps.setString(1, acc);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) return rs.getInt("id");

    }catch(Exception e){
        e.printStackTrace();
    }
    return -1;
}
// CHECK IF EMAIL OR PHONE ALREADY EXISTS
public static boolean exists(String email, String phone){
    try{
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT id FROM users WHERE email=? OR phone=?"
        );
        ps.setString(1, email);
        ps.setString(2, phone);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }catch(Exception e){
        e.printStackTrace();
    }
    return false;
}
public static void recomputeBalance(int userId){
    try(Connection con = DBConnection.getConnection()){

        PreparedStatement ps = con.prepareStatement(
            "UPDATE users u SET balance = (" +
            "   SELECT IFNULL(SUM(amount),0) FROM transactions WHERE user_id = ?" +
            ") WHERE u.id = ?"
        );

        ps.setInt(1,userId);
        ps.setInt(2,userId);
        ps.executeUpdate();

    }catch(Exception e){ e.printStackTrace(); }
}

}
