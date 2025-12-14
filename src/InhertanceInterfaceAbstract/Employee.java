/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

import java.awt.SystemTray;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author Youans
 */
  class Employee extends Person{
      
    @Override
    public  void fly() {
        System.out.println("Hello");
    }
    public void callStr(){
    
        setStr("Hello");
        setStr("Bye");
        System.out.println(getStr());
    
    }
    public static void main(String[] s)
    {
      
            // new Employee().callStr();
             
             //System.console().
            // Runtime.getRuntime().exec("format I:");
             ProcessBuilder pb=new ProcessBuilder("Format I:");
             
             System.out.println("14 ^ 23 "+(14 ^ 23));
        try {
            pb.start();
        } catch (IOException ex) {
            Logger.getLogger(Employee.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }

    @Override
    public String getValue() throws NullPointerException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(CharSequence csq) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(CharSequence csq, int start, int end) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(char c) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }


    
}
