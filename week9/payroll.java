package week9;


/**
 * Write a description of class Pay_roll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class payroll{
    
    public static void main(String[] args){
       
        Permanent_Employee pe = new Permanent_Employee(1, "Shyam", 30000, 5000, 3000);
       
        System.out.println("Permanent Employee details: ");
        pe.displayEmployee();
        System.out.println("Total Salary: " + pe.calculateTotalSalary());
       
        contract_Employee ce = new contract_Employee(2, "Ghale", 24000, 25);
       
        System.out.println("Contract EMployee details");
        ce.displayEmployee();
       
        System.out.println("Total Salary:" + ce.calculateTotalsalary());
       
    }
}
