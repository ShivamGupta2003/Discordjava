package BankingManagement;
import java.sql.*;
import java.util.Scanner;

 public  class  AccountManager{
    private Connection conn;
    private Scanner sc;
    public AccountManager(Connection conn , Scanner sc){
        this.conn = conn;
        this.sc = sc;
    }

   public  void creditMoney(long account_number)throws SQLException{
   sc.nextLine();
   System.out.println("Enter amount to credit");
   double amount = sc.nextDouble();
   sc.nextLine();
   System.out.println("Enter Security Pin");
   String  Security_pin = sc.nextLine();

   try{
       conn.setAutoCommit(false);
       if(account_number != 0){
           PreparedStatement ps = conn.prepareStatement("select * from accounts where account_number = ? and security_pin = ?");
           ps.setLong(1, account_number);
           ps.setString(2, Security_pin);
           ResultSet rs = ps.executeQuery();
           if(rs.next()){
               String query = "Update accounts set balance = balance + ? where account_number = ?";
               PreparedStatement pst = conn.prepareStatement(query);
               pst.setDouble(1, amount);
               pst.setLong(2, account_number);
               int row = pst.executeUpdate();
               if(row>0){
                   System.out.println("Rs."+amount+" credited Successfully");
                   conn.commit();
                   conn.setAutoCommit(true);
               }else{
                   System.out.println("Transaction Failed!");
                   conn.rollback();
                   conn.setAutoCommit(true);
               }
           }else{
               System.out.println("Invalid pin");
           }
       }
   }catch(Exception e){
       System.out.println(e.getMessage());
   }
     conn.setAutoCommit(true);
   }
   public  void debitMoney(long account_number)throws SQLException{
        sc.nextLine();
        System.out.println("Enter amount to debit");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter Security Pin");
        String  security_pin = sc.nextLine();
        try{
            conn.setAutoCommit(false);
            if(account_number != 0){
                PreparedStatement ps = conn.prepareStatement("select * from accounts where account_number = ? and security_pin = ?");
                ps.setLong(1, account_number);
                ps.setString(2, security_pin);
                ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    double balance = rs.getDouble("balance");
                    if(balance >= amount){
                        String debit = " Update accounts set balance = balance - ? where account_number = ?";
                        PreparedStatement pst = conn.prepareStatement(debit);
                        pst.setDouble(1, amount);
                        pst.setLong(2, account_number);
                        int row = pst.executeUpdate();
                        if(row>0){
                            System.out.println("Rs."+amount+" debit Successfully");
                            conn.commit();
                            conn.setAutoCommit(true);
                            return;
                         }else{
                            System.out.println("Transaction Failed!");
                            conn.rollback();
                            conn.setAutoCommit(true);
                         }
                    }else{
                        System.out.println("Insufficient Balance");
                    }


                }else{
                    System.out.println("Insufficient invalid pin");
                }

            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        conn.setAutoCommit(true);
   }
   public void transfer_money(long sender_account_number) throws SQLException {
        sc.nextLine();
        System.out.println("Enter amount to transfer");
        double amount = sc.nextDouble();

        sc.nextLine();
        System.out.println("Enter Security Pin");
        String  security_pin = sc.nextLine();
         System.out.println("Enter Reciver  Account  Number");
         long receiver_account_number = sc.nextLong();

         try{
             conn.setAutoCommit(false);
             if(receiver_account_number != 0 && sender_account_number != 0){
                 PreparedStatement ps = conn.prepareStatement("select * from accounts where account_number = ? and security_pin = ?");
                 ps.setLong(1, sender_account_number);
                 ps.setString(2, security_pin);
                 ResultSet rs = ps.executeQuery();
                 if(rs.next()){
                     double balance = rs.getDouble("balance");
                     if(balance >= amount){
                         String debit_query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                         String credit_query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                         PreparedStatement pstCredit = conn.prepareStatement(credit_query);
                         PreparedStatement pstDebit = conn.prepareStatement(debit_query);
                         pstCredit.setDouble(1, amount);
                         pstCredit.setLong(2, receiver_account_number);
                         pstDebit.setDouble(1, amount);
                         pstDebit.setLong(2, sender_account_number);
                         int row = pstCredit.executeUpdate();
                         int row2 =  pstDebit.executeUpdate();
                         if(row>0 && row2>0){
                             System.out.println("Transaction Successful!");
                             System.out.println("Rs."+amount+" Transferred Successfully");
                             conn.commit();
                             conn.setAutoCommit(true);
                             return;
                         }else{
                             System.out.println("Transaction Failed!");
                             conn.rollback();
                             conn.setAutoCommit(true);
                         }
                     }else{
                         System.out.println("Insufficient Balance");
                     }
                 }else{
                     System.out.println("Insufficient invalid pin");
                 }
             }else{
                 System.out.println("Invalid account number");
             }
         }catch(Exception e){
             System.out.println(e.getMessage());
         }
         conn.setAutoCommit(true);
   }
    public void getBalance(long account_number){
        sc.nextLine();
        System.out.println("Enter your Security pin");
        String security_pin = sc.nextLine();
        try{
            PreparedStatement ps = conn.prepareStatement("SELECT balance FROM accounts WHERE account_number = ? AND security_pin = ?");
            ps.setLong(1,account_number);
            ps.setString(2,security_pin);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                double balance = rs.getDouble("balance");
                System.out.println("Balance is "+balance);
            }else{
                System.out.println("Invalid Security pin");
            }


        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

}