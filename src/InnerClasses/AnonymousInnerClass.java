/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InnerClasses;

/**
 *
 * @author Youans
 */
public class AnonymousInnerClass {

    public void pop() {
        System.out.println("Pop it");
    }

    public static void main(String[] args) {
       

        Food f = new Food();
        f.aic.pop();
        //f.aic.hi();// there is no hi
        
        // test for interface
        FoodInterface f2=new FoodInterface();
        f2.a.pop();
        
    }
}

class Food {

    int x = 3;
    AnonymousInnerClass aic = new AnonymousInnerClass() {
        @Override
        public void pop() {
            super.pop(); //To change body of generated methods, choose Tools | Templates.
            System.out.println("hi " + x);
            
        }
        public void hi(){
            System.out.println("HI");}
    };
}

interface AnonymousInnerInterface{public void pop();}
class FoodInterface{
    AnonymousInnerInterface a=new AnonymousInnerInterface() {

        @Override
        public void pop() {
            System.out.println("Hi this is pop from anonymous interface");
        }
    };
}



//AnonymousInnerClass is a class created in runtime with no name extend an Class of the same type the current reference 
// refers to same case with class BUT the anonymous class here is some class implment the intercface of the current refrence