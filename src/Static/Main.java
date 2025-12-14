/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Static;

/**
 *
 * @author Youans
 */
public class Main {

    public static void main(String[] s) {
        Car[] cars = {new Car(), new Ferrary()};

        for (Car c : cars) {
            c.thisIsCar();// You can't override a static Method it's a class method 
            c.instanceMethod();
        }
        System.out.println("/////////////////////////////////");
        Car car2=new Car();
        Ferrary ferrary=new Ferrary();
        ferrary.instanceMethod();
        car2=(Car) ferrary;
        car2.instanceMethod();
        
        Car car=new Ferrary();
        car.thisIsCar();
        
        
        
        
    }
}
