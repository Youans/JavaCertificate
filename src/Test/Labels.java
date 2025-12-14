/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

/**
 *
 * @author Youans
 */
public class Labels {

    public static void main(String[] args) {
        int[] ia = {1, 3, 5, 7, 9};
        for (int x : ia) {
            for (int j = 0; j < 3; j++) {
                if (x > 4 & x < 8) {
                    continue;
                }
                System.out.print(" " + x);
                if (j == 1) {
                    break;
                }
                //continue;
            }
            //continue;
        }
    }
}