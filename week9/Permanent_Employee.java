package week9;


/**
 * Write a description of class permanent_employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Permanent_Employee extends Employees{
    int Houserentalalowance;
    int dearnessallowance;
   
    public Permanent_Employee(int employeeId, String name, double basicSalary, int Houserentallowance, int dearnessallowance){
        super(employeeId, name, basicSalary);
       
        this.Houserentalalowance = Houserentalalowance;
        this.dearnessallowance = dearnessallowance;
       
       
       
    }
    public double calculateTotalSalary(){
        return basicSalary + Houserentalalowance + dearnessallowance + bonus;
       
    }
   
   
   
   
   
}