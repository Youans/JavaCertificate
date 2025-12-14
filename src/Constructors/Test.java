/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans
 */
public class Test {

    public static void main(String[] args) {
        int[] a = new int[0];
        
        System.out.println(" a " );
    
        
    
    }

    public Test() {
        this(doStaff());// only compile if doStaff() is static where instance variables of class Test can't be created before calls to super is done
    }

    public Test(int x) {
    }

    public static int doStaff() {
        return 1;
    }
}
