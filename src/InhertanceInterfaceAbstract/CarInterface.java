/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

/**
 *
 * @author Youans
 */
 abstract interface CarInterface extends Appendable,Cloneable{
    
    //You Can Extends more than interface on another Interface BUT U CAN"T IMPLMENT INTERFACE ON ANOTHER INTERFACE
    public String getValue() throws NullPointerException;
    
}
