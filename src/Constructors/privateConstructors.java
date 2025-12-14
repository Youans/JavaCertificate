/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans
 */
public class privateConstructors {
    private  int var;
   private privateConstructors(int x)
   {
       this.var=x;
   }
   private privateConstructors(){}
   
   static public privateConstructors c=new privateConstructors(1);
  
   
   
   public static privateConstructors accessObject(){
       return new privateConstructors();
   
   }
  public void accessedMethod(){
      System.out.println("I'm an accessed method !");
  }
   
   
}
