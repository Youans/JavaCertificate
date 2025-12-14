/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Looping;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Youans
 */
public class ContinueStatment {

    public static boolean doSomething() {
        for (int i = 0; i < 3; i++) {
            System.out.println("In For Loop");
            return true;

        }
        return true;
    }

    public static void main(String[] args) {
        for (int i = 0, j = 0; (i < 10) && (j < 10); i++, j++) {
            System.out.println("i is " + i + " j is " + j);
        }


//        for (;;) {
//            System.out.println("Hello");
//
//        }



        System.out.println(doSomething());


        for (int i = 0; i < 3; i++) {
            //String string = args[i];
        }
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }
        while (true) {
            if (true) {
                break;
            }
            continue;
        }
        System.out.println("Hi");


        boolean isTrue = true;
        label:
        for (int i = 0; i < 10; i++) {
            while (isTrue) {

                System.out.println("Hi from Label ");
                //break label;
                break label;

            }
            System.out.println("For Body");
        }
        System.out.println("After Label");
        try {
            Scanner sc = new Scanner(System.in);
            int x = sc.nextInt();
            double y = sc.nextDouble();
        } catch (InputMismatchException e) {

            System.out.println("First Exception");
            return;
        } catch (IllegalStateException ex) {

            System.out.println("Second Exception");
        } finally {

            System.out.println("Finally");
        }


    }

    static void testException() {
    }
}
