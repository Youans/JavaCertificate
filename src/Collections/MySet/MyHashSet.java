/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.MySet;

import Collections.Car;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author Youans
 */
public class MyHashSet {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean[] flags = new boolean[6];
        Set s = new HashSet();
        flags[0] = s.add(1);
        flags[1] = s.add(1);// false sets can't have duplications
        flags[2] = s.add(new Integer("3"));
        flags[3] = s.add(new Car());
        flags[4] = s.add("ABC");
        flags[5] = s.add(new Car());// same hashcode as flag[3] hashcode func in Car return model*year once this is new object both has same hashcode as 0
        for (boolean b : flags) {
            System.out.println("Flag  " + b);
        }
        
        System.out.println("Print the set");
        for(Object o:s){// only prints 4 elments since flag[1] and flag[5] are rejected
            System.out.println(o);
        }
        
        
        Set s2=new TreeSet();
        s2.add("Car");
        s2.add(new Toy());
        for(Object o:s2){
            System.out.println("S2  "+o);   
        }
        LinkedHashSet<String> xx=new LinkedHashSet<String>();
        xx.add(":");
        System.out.println("xx  "+xx.iterator().next());
        PriorityQueue<String> p=new PriorityQueue<String>();
        p.add("Hi");
        System.out.println("Queue   "+p.poll());
    }
}
