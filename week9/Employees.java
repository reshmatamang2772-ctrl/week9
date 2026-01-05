package week9;


/**
 * Write a description of class Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employees{
     int employeeId;
     String name;
     double basicSalary;
     double bonus;
   
    public Employees(int employeeId, String name, double basicSalary){
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
       
       
       
    }
   
    public double calculateBonus(double bonus){
        return 0.1 * basicSalary;
       
    }
    public void displayEmployee(){
        System.out.println(employeeId);
        System.out.println(name);
        System.out.println(basicSalary);
       
    }
   

}
