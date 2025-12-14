/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections;

/**
 *
 * @author Youans
 */
public class Car implements Comparable<Car>{
    int model;
    int year;

    public Car(int model, int year){
    
        this.model=model;
        this.year=year;
        
    }
    public Car(){}
    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }
    
    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public int hashCode() {
        System.out.println("Hashcode called ");
        return model*year;
    }

    @Override
    public boolean equals(Object obj) {
        System.out.println("Equals called "+obj);
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Car other = (Car) obj;
        if (this.model != other.model) {
            return false;
        }
        if (this.year != other.year) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
       return "Car Model "+model+" production Year "+year;
    }

    @Override
    public int compareTo(Car car) {
      //  Car car=(Car)o;
        
        return (this.year<car.year)?-1:(this.year==car.year)?0:1;
   
    }


    
    
    
}
