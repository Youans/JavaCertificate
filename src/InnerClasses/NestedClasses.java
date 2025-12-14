/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InnerClasses;

/**
 *
 * @author Youans
 */
public class NestedClasses {
  public   static class Nested{
        public static void doStuff(){
            System.out.println("doStuff");};
    }
    public static void main(String[] args){
    
        NestedClasses.Nested nested=new NestedClasses.Nested();
    }
    
}
