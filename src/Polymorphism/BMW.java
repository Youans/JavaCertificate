/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

/**
 *
 * @author Youans
 */
public class BMW extends Car implements Designable{

    @Override
    public void giveColor() {
        System.out.println("Black");
    }

    @Override
    public void getCar() {
        System.out.println("BMW getCar");
    }
    
    
}
