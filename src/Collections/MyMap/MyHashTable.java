/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.MyMap;

import Collections.Car;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Youans
 */
// No more used
public class MyHashTable {

    public static void main(String[] args) {
        Car car1 = new Car(1, 2000);
        Car car2 = new Car(2, 2001);
        // Car car3=new Car(3,2002);

        Hashtable<Car, Car> hashMap = new Hashtable<Car, Car>();

        hashMap.put(car1, car1);
        //  hashMap.put(car1, car3); hashcode is being used as the id of the object in the map's key
        hashMap.put(car2, car2);

        // Car car=(Car) hashMap.get(new Car());

        Iterator iter = (Iterator) hashMap.entrySet().iterator();

        while (iter.hasNext()) {
            Map.Entry myCar = (Map.Entry) iter.next();
            Car mCar = (Car) myCar.getValue();
            // System.out.println("true?"+car1.equals(new Car()));
            
            System.out.println("Car Model " + mCar.getModel() + " Year " + mCar.getYear());
           

        }
        System.out.println("///////////////////////////////// now get one entry");
        Car targetCar = (Car) hashMap.get(new Car(1, 2000));// get next year
        System.out.println("targetCar   " + targetCar.getModel() + "   year " + targetCar.getYear());

    }
}
