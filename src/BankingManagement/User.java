package  BankingManagement;
import java.sql.Connection;
import  java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.xml.transform.Result;


public class User {
    private Connection conn;
    private Scanner sc;

    public User(Connection conn, Scanner sc){
        this.conn = conn;
        this.sc = sc;
    }

    public  void register(){
        sc.nextLine();
        System.out.println("Enter your full name ");
        String fullName = sc.nextLine();
        System.out.println("Enter your email");
        String email = sc.nextLine();
        System.out.println("Enter your password");
        String password = sc.nextLine();
        if( userExist(email)){
            System.out.println("User Already Exists for this Email Address!!");
            return;
        }

        String registerQuery = "INSERT INTO User(full_name , email, password) VALUES (?,?,?)";
        try{
            PreparedStatement ps = conn.prepareStatement(registerQuery);
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, password);
            int rows = ps.executeUpdate();
            if(rows > 0){
                System.out.println("User Registered Successfully!!");
            }else{
                System.out.println("Error Registering User!!");
            }


        }catch (SQLException e){
            System.err.println(e.getMessage()+ e.getErrorCode());
        }

    }
    public  String login() {
        sc.nextLine();
        System.out.println("Enter your email");
        String email = sc.nextLine();
        System.out.println("Enter your password");
        String password = sc.nextLine();

        String login_query = "SELECT * FROM user WHERE email = ? AND password = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(login_query);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return email;
            } else {
                return null;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

    public  boolean userExist(String email){
        String query = " select * from user where email = ?";
        try{
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
           if (rs.next()) {
               return true;
           }else{
               return false;}

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }
}