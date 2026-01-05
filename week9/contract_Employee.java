package week9;


/**
 * Write a description of class contract_employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
  public class contract_Employee extends Employees{
    int working_days;
    public contract_Employee(int employeeId, String name, double basicSalary, int working_days){
        super(employeeId, name, basicSalary);
       
        this.working_days = working_days;
    }
   
    public double calculateTotalsalary(){
        return basicSalary + working_days;
       
    }
   
   
}
   
   
   
   
   
