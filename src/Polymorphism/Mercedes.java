/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

/**
 *
 * @author Youans
 */
public class Mercedes extends Car{
    public void getMercedes(){}

    @Override
    public void myMerciedesCar() {
        System.out.println("ChildMercides Car");
    }


    @Override
    public String toString() {
        return "YouYou";
    }

    @Override
    public String canBeMoreRestrictive() {
        return super.canBeMoreRestrictive();
    }
//        @Override
//    public boolean canBeMoreRestrictive() {
//        return true; // Error can't overload method and change it's return type unless you change the arguments
//    }
    
    
}
