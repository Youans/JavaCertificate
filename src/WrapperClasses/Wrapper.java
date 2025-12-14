/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package WrapperClasses;

/**
 *
 * @author Youans
 */
public class Wrapper {
    public static void main(String[] args){
        
        Double d=Double.valueOf("44.5");
       // Double d2=;
        
        System.out.println("Val ");
        System.out.println(d instanceof  Double);
        System.out.println("Parse ");
//        System.out.println(Double.parseDouble("44.5")) instanceof  Double);
        System.out.println();      
      //  System.out.println("d valOf "+d+" d2 Parse "+d2);
        System.out.println(Boolean.valueOf("Trds"));
        
        int x=0;
        System.out.println(x++);
        System.out.println(x++);
        System.out.println(x);
        
    
    
    }
    
    
}
