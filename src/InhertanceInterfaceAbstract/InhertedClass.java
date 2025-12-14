/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

import sun.management.counter.Variability;

/**
 *
 * @author Youans
 */
public class InhertedClass extends Car{
    int variable;
    //You can't call instance variable from parent class here You can't Redclare here in Declration area
    public void hi(){
        System.out.println("Test"+variable);
        System.out.println("Test"+super.variable);
    
    }
  
    public static void main(String[] s)
    {
        
        new InhertedClass().hi();
    }
}
