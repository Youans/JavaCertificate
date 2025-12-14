/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class Exceptions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    }
}

class Q87 {

    public void doStaff() {
        throw new IllegalArgumentException(); // Remember IllegalArgumentException is runtime exception compiler doesn't know it's an exception yet
    }
}

class Q88 {

    public static void main(String[] args) {
        System.out.println("1");
        try {
            return;//#1
        } catch (Exception e) {
        } finally {
            System.out.println("hi");// hi will be printed even with return; in line #1
            //finally block dominates the return statement
        }
    }
}

class Q91 {

    public static void main(String[] args) {
        //http://www.javachamp.com/questions/how-to-write-nested-try-catch-in-java.xhtml
    }
}

class Q92 {

    public static void main(String[] args) {
    }

    static void func() throws IOException {
        try {
        } catch (RuntimeException e) {
        }
    }
}

class Q95 {

    interface A {

        void doStaff() throws IOException;
    }

    class B implements A {

        @Override
        public void doStaff() throws IOException {

            System.out.println("Hi");
        }
    }

    public static void main(String[] args) {
        //    Q95 q=new Q95();
        Q95.A a = new Q95().new B();
        try {
            a.doStaff();// must place between try and catch
        } catch (IOException ex) {
        }
    }
}

class Q99 {

    public static void main(String[] args) {


        Double d = -4.0;



        try {

            d /= 0;

        } catch (ArithmeticException e) {

            System.out.println("EXCEPTION!");

        } finally {

            System.out.println(d);//-infinity if d is postive then: infinity
            //Doubles and floats doesn't produce ArithmeticException when dividing by 0.
            // if int then the first value of int will be printed in finally

        }


    }
}
// VI for overriding functoin that throw a checked exception the overriden func either throws the same type exception or throw a child 
//of that excpetion or don't throw any exceptions
// VI when you throw new CHeckedEXception next line if found won't exceute it will compile fail
//The only one condition when finally is not executed, is when "exit" is included in the code."Exit" causes forced termination of the program.