/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Exceptions_Assertions;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author Youans
 */
class MyException extends Exception {
}

public class BroaderExceptions {
static Integer i;
    public static void main(String[] args) { 
        try {
            int x=7/0;
            
            String s=i.toString();
        } catch (RuntimeException x) {
            
            JOptionPane.showMessageDialog(null, x ,"error",JOptionPane.OK_CANCEL_OPTION);
            
            //JOptionPane.showMessageDialog(null, x.getStackTrace());
        }
    }
}
