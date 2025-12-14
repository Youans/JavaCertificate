/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Overload_WideningBoxingVararg;

/**
 *
 * @author Youans
 */
public class Main {

    public void go(short x, short y) {
        System.out.println("Go(long,long)");
    }

    public void go(Integer x, Integer y) {
        System.out.println("Go(Integer,Integer)");
    }

    public void go(int... x) {
        System.out.println("Go(...x)");
    }

    public static void main(String[] ssss) {
        Main test=new Main();
        
        int x=3;
        int y=5;
        
        test.go(x,y);       // Widening Wins
        
        test.go(x,y);       //Comment go(long,long) or make it go(short,short):: Boxing Wins
    
        // So the piroiety of voerloading goes like this 1-Same go(int,int) 2-widening go(long,long) 3-Boxing go(Integer,Integer) 4-Vararg go(int... x)
    }
}
