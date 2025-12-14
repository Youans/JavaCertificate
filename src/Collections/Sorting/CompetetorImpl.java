/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.Sorting;

import Collections.Car;
import java.util.Comparator;

/**
 *
 * @author Youans
 */
public class CompetetorImpl implements Comparator<Car>{

    @Override
    public int compare(Car c1, Car c2) {
      return (c1.getYear()<c2.getYear())?-1:(c1.getYear()==c2.getYear())?0:1;  // remember -1 smaller list up 0 equals +1 list down
    }
    
}
