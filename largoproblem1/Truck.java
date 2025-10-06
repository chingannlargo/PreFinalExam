/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package largoproblem1;

/**
 *
 * @author User
 */
public class Truck extends AbstractVehicle {
    private int max_load;

    public Truck(String brand, String Model, int year, Engine engine) {
        super(brand, Model, year, engine);
    }

    public int getMax_load() {
        return max_load;
    }

    public void setMax_load(int max_load) {
        this.max_load = max_load;
    }
    
    
     public void start_engine(){
       System.out.println("Truct engine roars to life: Heavy-duty ignition. ");
   }
   public void top_engine(){
       System.out.println("Truck engiine shut down: "); 
   }

    @Override
    public String toString() {
        return "Truck{" + "max_load=" + max_load + '}';
    }
    
}
