/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Other;

/**
 *
 * @author Youans
 */
public class Vararg {
    public void doStaff(String... x)
    {
        int i=0;
       for(String str:x)
            System.out.println(x[i++]);
        System.out.println(i);
    
    }
       public static boolean isCompiled(int y,int... x)
   {
       System.out.println("y is "+y);
       return true;}
    public static void main(String[] s)
    {
        new Vararg().doStaff("My","Name","Is","Youans"); 
                
        System.out.println(isCompiled(2));
        System.out.println(isCompiled(2,23,4,5));
        
        
    }

    
}
