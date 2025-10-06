/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package largoproblem1;

/**
 *
 * @author User
 */
public class AbstractVehicle {
    private String brand;
    private String Model;
    private int year;
    private Engine engine;

    public AbstractVehicle(String brand, String Model, int year, Engine engine) {
        if(engine== null) {
            throw new
           IllegalArgumentException("Vehicle must have an engine!" );             
        
    }    
        this.brand = brand;
        this.Model = Model;
        this.year = year;
        this.engine = engine;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String Model) {
        this.Model = Model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "brand=" + brand + ", Model=" + Model + ", year=" + year + ", engine=" + engine + '}';
    }
public abstract void strat_engine();
public abstract void stop_engine();
}
