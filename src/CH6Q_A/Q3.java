/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package CH6Q_A;

import java.io.File;
import java.text.NumberFormat;

/**
 *
 * @author Youans
 */
public class Q3 {

    public static void main(String[] args) {

//        Integer i = 127;
//        Integer p = 127; 
//        if (i == p) {
//            System.out.println("i and p are the same object");// will show 127-127 ok otherwise will fail
//        }
//        if (i.equals(p)) {
//            System.out.println(" i and p contain the same value");// will show
//        }
        System.out.println("True?  "+new Integer(2).equals(2));
        System.out.println("True?  "+(new Short((short)200)==200));
        System.out.println(3f==3);
        System.out.println(new Integer(3+2));
        NumberFormat.getInstance().format(2);
    }
}
