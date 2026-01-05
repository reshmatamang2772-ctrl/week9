package week9;


/**
 * Write a description of class saving_account here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class saving_account extends Bank_Account
{
    double interest_rate;
   
    public saving_account(int accountnumber, String accountholdername, double balance, double interest_rate){
        super(accountnumber, accountholdername, balance);
       
        this.interest_rate = interest_rate;
       
    }
   
    public double calculateinterest(){
        return super.getbalance() * interest_rate / 100;
       
    }
}