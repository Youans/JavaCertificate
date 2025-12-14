/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;
import java.sql.SQLException;

/**
 *
 * @author Youans
 */
public class FiatCar2ExceptionSub extends Car2Exception {

    @Override
    public void canModifyExceoption() throws SocketException {//You can remove throws line but the problem is that you MUST throws the exception then you
                    //Try to call the method
    }

//       @Override
//    public void canModifyExceoption() throws SQLException {  can't Compile Syntax of Method differs from Parent ++ SQLException isn't a sub class of 
    //IOException
//       
//    }
//    
    public static void main(String[] args) {
    
        Car2Exception car=new FiatCar2ExceptionSub();
        try {
            car.canModifyExceoption();
        } catch (IOException ioex) {
        }
        //You can throws IOException cuz SocketException ISA IOException but IOException isn't SocketException 
        
        
        
        
    }
}
