/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package largoproblem1;

/**
 *
 * @author User
 */
public class Car extends AbstractVehicle {
    private int num_doors;

    public Car(int num_doors, String brand, String Model, int year, Engine engine) {
        super(brand, Model, year, engine);
        this.num_doors = num_doors;
    }

    public int getNum_doors() {
        return num_doors;
    }

    public void setNum_doors(int num_doors) {
        this.num_doors = num_doors;
      }
    
   public void start_engine(){
       System.out.println("Car engine Start: smooth ignition. ");
   }
   public void top_engine(){
       System.out.println("Car engine Stopped: "); 
   }

    @Override
    public String toString() {
        return "Car{" + "num_doors=" + num_doors + '}';
    }
     


}

   
    

