/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

/**
 *
 * @author Youans
 */
public class Scope {
    public static int val=3;
    public void func(){
        val=5;
       // int val=3;
        for (int val = 3; val < 10; val++) ;
        System.out.println(val);
    
    }
    interface local{public static final int x=3;}
    
//  w
    public void widend(Integer  i){
        System.out.println("Integer here");
    }
    public void widend(Object i){
        System.out.println("Obejct here");
        System.out.println(i.getClass());
    }
    public static void main(String[] args)
    {
        new Scope().func();
        System.out.println(
        local.x);
        
        short x=2;
       // new Scope().widend(1,true);
        new Scope().widend(x);
    }
}
