package week9;


/**
 * Write a description of class Bank_account here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bank_Account{
    int accountnumber;
    String accountholdername;
    double balance;
   
    public Bank_Account(int accountnumber, String accountholdername, double balance){
        this.accountnumber = accountnumber;
        this.accountholdername = accountholdername;
        this.balance = balance;
       
       
    }
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    public double getbalance(){
        return balance;
    }
}