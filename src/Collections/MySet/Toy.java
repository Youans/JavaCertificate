/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.MySet;

/**
 *
 * @author Youans
 */
public class Toy implements Comparable{

    @Override
    public String toString() {
        return "AnotherCar";
    }

    @Override
    public int compareTo(Object o) {
        return this.toString().compareTo((String)o); // that will make toy object comparable to string calling compaeTo(String) in Class String
   
    }


    
    
}
