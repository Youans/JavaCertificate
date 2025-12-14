/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package IO.serialization;

import java.io.Serializable;

/**
 *
 * @author Youans
 */
public class Dog implements Serializable{
    int z;
    transient Collar c=new Collar(2);
    
}
