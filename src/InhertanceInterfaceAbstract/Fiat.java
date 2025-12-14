/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

import java.io.FileNotFoundException;

/**
 *
 * @author Youans
 */
public class Fiat extends Car{

    
    @Override
    public Object getNormalY() {float f=(float) 9.0;
        System.out.println("F "+f);
        return new Object(); //To change body of generated methods, choose Tools | Templates.
    }
    public static void main(String[] args){
        try {
            Car c=new Fiat();
            System.out.println("Test  "+c.getNormalY());
        } catch (Exception ex) {
            System.out.println("EX  "+ex.getClass().getName());
        }
    }
    
}
