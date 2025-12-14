/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Exceptions_Assertions;

/**
 *
 * @author Youans
 */
public class Excercise {

    private static int x = 7;

    public static void main(String[] args) {
        String s = "";
        //  System.out.println(x);
        switch (x) {
            default: {
                s += "Default ";
            }
            case 44: {
                s += "44 Case";
            }
        }
        System.out.println(s);
    }

    static {
        x++;
    }
}
