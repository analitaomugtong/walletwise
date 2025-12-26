package model;

public class User {

    // 🔹 PUBLIC fields – ginagamit ng buong system
    public int id;
    public String fullname;
    public String email;
    public String phone;
    public String role;
    public String status;
    public double balance;

    // 🔹 empty constructor (needed by DAO)
    public User(){}

    // 🔹 optional full constructor
    public User(int id, String fullname, String email, String phone,
                String role, String status, double balance){
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.status = status;
        this.balance = balance;
    }

    // 🔐 ID getter – para sa admin self-protection
    public int getId(){
        return id;
    }
}
