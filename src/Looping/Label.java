/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Looping;

/**
 *
 * @author Youans
 */
public class Label {

    public static void main(String[] args) {
        int age = 5;
        outer:
        while (age <= 21) {
            age++;

            if (age == 16) {
                System.out.println("get your driver's license");
                continue;
            }
            System.out.println("Another Year");


        }


    }
}
