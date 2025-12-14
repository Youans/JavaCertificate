/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism.Lists;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Youans
 */
public class Parent {
    public void see(List<String> list){
        System.out.println("In Parent List<String>");
    
    }
    
//    public void see(List<Integer> lists){
//        System.out.println("In Parent List<String>");
//    
//    }
//    
    
}
class Child extends Parent{
     public void see(List list){
     
         System.out.println("Inside See Child");
     }   
     public static void main(String[] args){
         Parent par=new Child();
         par.see(new ArrayList<String>());
         
     }

}