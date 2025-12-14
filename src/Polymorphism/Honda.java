/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

/**
 *
 * @author Youans
 */
public class Honda extends Car{

    @Override //OK !
    public Honda canReturnSubType() {
        return new Honda();//As long as Honda isA Car so it doesn't affect on the return type nature the both will return the same kind :)
    }
    
    
}
