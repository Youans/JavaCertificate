/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.MyMap;

import Collections.Dog;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Youans
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Map map=new HashMap<Object, Object>();
        
        map.put(new Dog("max"), "MyDog");
        map.put(new Dog("max"), "MyDog");
        
        System.out.println(map.get("Max"));//:( hashcode Ok but equals fails
        System.out.println("max");//OK:) hashcode and equals are good w
        //for any duplicate entry have the same key it'll perform as an one entry
        
     
    }
}
