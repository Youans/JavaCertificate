/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package GarbageCollector;

import java.util.Date;
import javax.xml.crypto.Data;

/**
 *
 * @author Youans
 */
public class Main {
    public static void main(String[] args){
        Runtime rt=Runtime.getRuntime();
        //System.out.println("Total Memo "+rt.totalMemory());
        System.out.println("Free Memo  "+rt.freeMemory());
        Object[] objects=new Object[1000];
        for (int i = 0; i < 1000; i++) {
            objects[i]=new String();
            objects[i]=null;
            //  rt.gc();
            
        }
             objects=null;
          //rt.gc();
      //  System.out.println("Total Memo "+rt.totalMemory());
        System.out.println("Free Memo  "+rt.freeMemory());
        

        
        // System.out.println("Total Memo "+rt.totalMemory());
        System.out.println("Free Memo  "+rt.freeMemory());
        int[][] arr={{1,2,},{3,2}};
      //  System.out.println(arr[0][2]);
    }
    
}
