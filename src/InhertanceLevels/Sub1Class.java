/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceLevels;

/**
 *
 * @author Youans
 */
public class Sub1Class extends SuperClass{
   
    public Sub1Class() {
        
        System.out.println("Hi from Sub1");
    }
//        public Sub1Class(int y){
//        super(y);
//    }
    
    public void Sub1ClassMethod(){
        System.out.println("Sub1 Class Method");
    }
    public void changStaticVar(){SuperClass.staticVar=1;}
    
    public Sub1Class testCovariantreturn(){
    return null;
    }
    
    
    
}
