/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package accessModfiers;

import newpackage.Army;

/**
 *
 * @author Youans
 */
public class Solder extends Army{
    private int x;

//    @Override
//    protected String getStr() {
//        return super.getStr();
//    }
    
    //Actually Sub classes can't even see the super protected members the Compiler frist inistiate an object at runtime of the super class and access by it
    //The subclass can see the protected member only through inheritance.
    
    
//    static public void main(String[] args)
//    {
//    
//        Army army=new Army();
//        Solder solder=new Solder();
//        
//        //army.getStr();    You Can't access portected type in a class in another Package Unless Your Class INHERTED IT
//        
//    System.out.println(solder.getStr());
//    
//    }
    
    public void funcParent(){}
    
}
