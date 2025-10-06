/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package largoproblem1;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        Engine carEngine = new Engine(150, "Gasoline");
        Car car= new Car(4, "Toyota" , "Corolla", 2022, carEngine);
        car.start_engine();
        System.out.println(car);
        car.stop_engine();
        
        Engine truckEngine = new Engine(400, "Diesel");
        Truck truck = new Truck ( "Volvo", "FH16", 2023, truckEngine);
        truck.start_engine();
        System.out.println(truck);
        truck.stop_engine();
    }
}
