/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceLevels;

/**
 *
 * @author Youans
 */
public class SuperClass {
    protected int variable=0;
    protected static int staticVar;
    public SuperClass(){
        System.out.println("Hi From Super");
    }
    public SuperClass(String str){
        System.out.println(str);
    }
//    public SuperClass(int x){
//        System.out.println("X is "+x);
//    }
    public void SuperClassMethod(){
        System.out.println("Super Class Method");
    }
    
    
    
    
}
