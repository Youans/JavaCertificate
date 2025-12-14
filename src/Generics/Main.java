/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Generics;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Youans
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        Adder adder=new Adder();
        adder.insert(1, list);
       // System.out.println("ListSize "+adder.addAll(list));
            for(Object o:list){
        	
        	System.out.println(o.getClass());
        }
            List oldList=(List) list;
                 for(Object o:oldList){
        	
        	System.out.println(o.getClass());
        }
    }

    static class Adder {

        public int addAll(List list) {
            int total=0;
            for (Object element : list) {

                total +=(Integer) element;
            }
            return total;
        }
        
        public void insert(int element,List list){
        
            list.add(element); // compiles fine
            list.add("Youans");
        }
    }
}
