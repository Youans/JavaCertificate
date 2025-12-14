/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InitlizationBlock;

/**
 *
 * @author Youans
 */
public class Child extends Father{
    static{
        System.out.println("Child Static");
    }
    {
        System.out.println("Child Instance");
    }
}
