/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import java.util.HashMap;
import java.util.Iterator;

/**
 *
 * @author Youans
 */
public class Enums {

    private static int x = 2;

    public enum Numbers {

        ONE(1), TWO(2), THREE(3) {
         
            public int getValue(double x) {
                return 9;
            }
        };

        Numbers(int val) {
            this.valueX = val;
        }
        private int valueX;

        public int getValue() {

            System.out.println("getValue ALL");
            return this.valueX;
        }
    }

    public static void main(String[] args) {
        {
            int y=4;
            System.out.println("Hi "+x);}
        //      Numbers numsNumbers;
        System.out.println(Numbers.ONE);
        System.out.println(Numbers.ONE.valueX);
        for(Numbers n:Numbers.values()){
            System.out.println("&&&  "+n.getValue());}
        System.out.println(Enums.x);
        System.out.println(Numbers.values());
        System.out.println("Hi " + Numbers.THREE.getValue());
//        HashMap<String, String> h = new HashMap<String, String>();
//        h.put("1", "one");
//        h.put("2", "two");
//        h.put("3", "three");
//        h.put("3", "three");
//
//        System.out.println("Removed " + h.remove("3"));
//        Iterator it= h.entrySet().iterator();
//        while(it.hasNext()){
//            System.out.println("Hash "+it.next());
//        }
    }
}
