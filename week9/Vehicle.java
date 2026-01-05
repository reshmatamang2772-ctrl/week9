package week9;


/**
 * Write a description of class vehicle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vehicle {
    int vehicleID;
    String brand;
    double basePrice;
   
    public Vehicle(int vehicleID, String brand, double basePrice){
        this.vehicleID = vehicleID;
        this.brand = brand;
        this.basePrice = basePrice;
       
    }
   
   

   
    public void displayVehicleInfo(){
        System.out.println(vehicleID);
        System.out.println(brand);
        System.out.println(basePrice);
    }
   
    public double calculateTax(){
        return 5000;
    }
   
   
}
