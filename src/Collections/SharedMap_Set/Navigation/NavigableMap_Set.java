/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.SharedMap_Set.Navigation;

import java.util.Arrays;
import java.util.TreeSet;

/**
 *
 * @author Youans
 */
public class NavigableMap_Set {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        TreeSet<Integer> tree=new TreeSet<Integer>();
        tree.add(1);
        tree.add(2);
        tree.add(3);
        tree.add(4);
        tree.add(4);
        tree.add(5);
        tree.add(6);
        tree.add(6);
        tree.add(7);
        
        System.out.println("lower "+tree.lower(3));// just before 4
        System.out.println("floor "+tree.floor(4));// just before or Equal 4
        System.out.println("higher "+tree.higher(5));// just after  5  >> 
        System.out.println("lower "+tree.ceiling(6));// just after or equal 6
        
    }
}
