/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.Sorting;

import Collections.Car;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Youans
 */
public class Main {

    public static void main(String[] args) {


        List<Car> list = new ArrayList<Car>() {
            {
                add(new Car(3, 3));
                add(new Car(2, 2));
                add(new Car(1, 1));
            }
        };
        for (Car c : list) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        Collections.sort(list);
        System.out.println("After Comparable sortng///////////////////");
        for (Car c : list) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        System.out.println("After Competetor sortng///////////////////");
        Collections.sort(list);
        for (Car c : list) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        System.out.println("Sorting array////////////////////////");
        Car[] array = {new Car(3, 3), new Car(2, 2), new Car(1, 1)};
        for (Car c : array) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        System.out.println("After Competetor sortng by Array///////////////////");

        Arrays.sort(array);
        for (Car c : array) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }

        System.out.println("Sorting array[] Strings////////////////////");
        String[] arr = {"Mena", "Abanoub", "Youans", "Beshoy", "Hany"};
        for (String s : arr) {
            System.out.print(s + " ");
        }
        System.out.println("After sorting////////////////");
        Arrays.sort(arr);
        for (String s : arr) {
            System.out.print(s + " ");
        }
        // Testing as List
        System.out.println("\n\n\n\n");
        arrayToList();
        System.out.println("\n\n\n\n");
        toArrayTest();
    }

    public static void arrayToList() {
        Car[] carArray = {new Car(3, 3), new Car(1, 1), new Car(2, 2)};
        List<Car> list = Arrays.asList(carArray);
        System.out.println("Array before using asList");
        for (Car c : carArray) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        System.out.println("Array after using asList");
        list.set(0, new Car(55, 2014));
        System.out.println("Just made change to the list");

        System.out.println("Print List///////////////////");
        for (Car c : list) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        System.out.println("Print Array///////////////////WatchOUT the Array changed with the change onList");
        for (Car c : carArray) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
    }

    public static void toArrayTest() {
        List<Car> list = new ArrayList<Car>() {
            {
                add(new Car(3, 3));
                add(new Car(2, 2));
                add(new Car(1, 1));
            }
        };

        Car[] cars = new Car[list.size()];
        cars = (Car[]) list.toArray(cars);
        for (Car c : cars) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }
        cars[0].setYear(2014);
        cars[0].setModel(55);
        for (Car c : list) {
            System.out.println("Car  " + c.getModel() + "  year " + c.getYear());
        }

    }
}


// when using Arrays.asList the returned list and the array both are synchorized with any changes
