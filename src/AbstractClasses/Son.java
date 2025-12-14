/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package AbstractClasses;

/**
 *
 * @author Youans
 */
abstract public class Son extends Father{

    @Override
    public void giveBirth() {
        System.out.println("Hi ");
        
    }
    
    public void testFatherConstructor(){
    
        Father father=new Father() {

            @Override
            public void giveBirth() {
                System.out.println("Hello");
                
            }
        };
        father.giveBirth();
    }
    public static void main(String[] str){
        new Son(){}.testFatherConstructor();
    
        
    }
    
}
