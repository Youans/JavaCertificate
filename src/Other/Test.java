/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Other;

import accessModfiers.Medic;


/**
 *
 * @author Youans
 */
public class Test {
    
    public void hi(){
        
        String[] str={"I'm","Youans"};
        main(str);
    
    }
    
    public static void main(String[] args){
        //System.out.println("X   "+InterfaceTestCons.X);
        new Test().hi();
        System.out.println("Test "+args.length);
        Medic m=new Medic();
       m.funcChild();
       m.funcParent();
    }
}
