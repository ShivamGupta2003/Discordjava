package BankingManagement;

import java.security.PrivateKey;
import java.sql.*;
import java.util.Random;
import java.util.Scanner;

public class Account {
    private final Connection conn;
    private final Scanner sc;
     public  Account(Connection conn , Scanner sc){
        this.sc = sc;
        this.conn = conn;
    }


    public  long open_Account( String email){



      if(!account_exists(email)){
          sc.nextLine();
          String open_account_query = "Insert into accounts ( account_number , full_name , email, balance , security_pin) values (?,?,?,?,?)";
          System.out.println("Enter full name ");
          String full_name = sc.nextLine();

          System.out.println("Enter balance");
          double balance = sc.nextDouble();
          sc.nextLine();
          System.out.println("Enter security pin");
          String security_pin = sc.nextLine();

          try{
              long account_number =  getAccount_number(email);
              PreparedStatement ps = conn.prepareStatement(open_account_query);
              ps.setLong(1, account_number);
              ps.setString(2, full_name);
              ps.setString(3, email);
              ps.setDouble(4, balance);
              ps.setString(5, security_pin);
              int result = ps.executeUpdate();
              if(result > 0){
                  return account_number;
              }else{
                  throw new RuntimeException("Account Creation faildfound");
              }

          }catch(SQLException e){
              System.out.println(e.getMessage());
          }

    }
      throw new RuntimeException("Account Already Exist");
}
    public long getAccount_number (String email){
        String query = "select account_number from accounts where email = ?";
        try{
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1 , email);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getLong("account_number");
            }else{
               return   generateAccountNumber();
            }



        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        throw  new RuntimeException("Account number not Exist");
    }
    public boolean account_exists(String email){
        String query = "select * from accounts where email =?";
        try{
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;

            }else{
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private long generateAccountNumber(){
        try{
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT account_number from accounts ORDER BY account_number DESC LIMIT 1");
            if(rs.next()){
                long accountNumber = rs.getLong("account_number");
                return accountNumber +1;
            }else{

                return 10000100;
            }
        }catch (Exception e){
            System.out.println("aya gya hu yahi hai ");
            System.out.println(e.getMessage());

        }
        return 10000100;
    }
}


