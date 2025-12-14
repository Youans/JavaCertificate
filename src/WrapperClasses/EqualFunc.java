/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package WrapperClasses;

/**
 *
 * @author Youans
 */
public class EqualFunc {

    public static void main(String[] args) {

        Integer n1 = 3000;
        Integer n2 = 3000;

        if (n1 != n2) {
            System.out.println("Not the same");  //Output: not the same
        }
        if (n1.equals(n2)) {
            System.out.println("Same to Equal"); //Output: Same to the Equal
        }

        Integer n3 = 300;
        Integer n4 = 300;
        if (n3 != n4) {
            System.out.println("Not the same"); ////Output:NOT WON'T CONCIDER THAT N3!=N4  Actually n3=n4 
        }
        //Why:? In order to save memory, two instances of the
        //following wrapper objects (created through boxing), will always be == when their
        //primitive values are the same:
        //■ Boolean
        //■ Byte
        //■ Character from \u0000 to \u007f (7f is 127 in decimal)
        //■ Short and Integer from -128 to 127
        //        
    }
}
