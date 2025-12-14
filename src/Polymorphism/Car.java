/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

/**
 *
 * @author Youans
 */
public class Car extends Vehicle{
    public int x;
    public static int y;
    public void getCar(){
        System.out.println("Inside Car");
    }
    public void myMerciedesCar(){
        System.out.println("ParentMercides");
    }
    
    protected String canBeMoreRestrictive(){
    
        return null;
    }
    
    
    public Car canReturnSubType(){
        return new Car();
    }
    
    public final String str="Car";
    
    
}
