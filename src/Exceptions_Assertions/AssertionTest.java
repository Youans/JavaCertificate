/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Exceptions_Assertions;


/**
 *
 * @author Youans
 */
public class AssertionTest {
    public String toString(){
        return "Made In Egypt";
    }
    public static void addNumber(int num)
    {
     
        
        
        System.out.println(new AssertionTest());
       // assert(num>10): "This is Error";
        //assert (num>5): "Error Line "+Thread.currentThread().getStackTrace()[1].getLineNumber();
       // assert (num>5):m=5;
        System.out.println("Number "+num);
        
    
    }
    public static void main(String[] args) throws Exception
    {
     
        int m=2;
        System.out.println(m=4);
        int i=3;
        switch(i)
        {
        
            case 3:
                break;
            default :assert(false): "Default in Switch Reached ";
                break;
        
        }
           throw new Exception();
        
       // addNumber(3);
    
    }
    
    
    
}
