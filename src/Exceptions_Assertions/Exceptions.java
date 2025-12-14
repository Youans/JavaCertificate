/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Exceptions_Assertions;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class Exceptions {
    public static void main(String[] args)
    {
        try{
           
                //throw new Exception();
            
        }
        finally{
            System.out.println("This is Ducked Exception");
        }
        try {
            new Exceptions().doStaff();
        } catch (Exception ex) {
            System.out.println("Caught Exception");
        }
    
    }
    public void doStaff()throws Exception
    {
        doMoreStaff();
        System.out.println("Hello you can reach here even if you threw an Exception");
    }

    private void doMoreStaff() throws Exception{
        throw new Exception();
    }
    
}
