/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InnerClasses;

/**
 *
 * @author Youans
 */
public class Start {

    private int x = 7;
    int y;
//    private InnerClass innerClass=new InnerClass();
    public void outerMethod(){
        
    }
    class InnerClass {
       int x=2;
        public void seeOuter() {
            
            System.out.println("Test "+Start.this.x);
            System.out.println("Inner x is " + x+"  Outer x is "+Start.this.x);
        }
    }

    public static void main(String[] args) {

        //Start.InnerClass innerClass=new Start.InnerClass(); can't refer cuz static context
//        Start s=new Start();
//        s.innerClass.seeOuter();
//        
//        
        Start.InnerClass c = new Start().new InnerClass();
        c.seeOuter();
//        
// 
        

        new Start().innerFunctionClass();
    }

    public void innerFunctionClass() {
         class InnerFuncClass {

            public void seeOuter() {
                System.out.println("innerFunctionClass Outer x is " + x);
            }
            
        }
            InnerFuncClass innerFuncClass=new InnerFuncClass();
            innerFuncClass.seeOuter();
            
    }
 
}
