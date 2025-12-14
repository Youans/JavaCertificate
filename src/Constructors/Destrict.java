/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans
 */
public class Destrict extends City{
    int x=15;
    public Destrict(){super(null);getName();}

    @Override
    public void getName() {
        System.out.println("Child value is "+x);
    }
    
    
    
}
