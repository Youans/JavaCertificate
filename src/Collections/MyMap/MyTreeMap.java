/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.MyMap;


import Collections.Car;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/**
 *
 * @author Youans
 */
public class MyTreeMap {
    
    public static void main(String[] args){
    
        TreeMap<Integer,Car> treeMap=new TreeMap<Integer, Car>();
        
        
        treeMap.put(1, new Car(20,2000));
        treeMap.put(2, new Car(21,2001));
        
        for (Map.Entry entry : treeMap.entrySet()) {
            
        }
        
    }
}
