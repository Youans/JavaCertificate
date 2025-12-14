/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceLevels;

import newpackage.Army;

/**
 *
 * @author Youans
 */
public class Sub2Class extends Sub1Class {
    
    public Sub2Class() {
       
  
    }

    public int getVariable() {
        return variable;
    }
    
    public void changSaticVar(){
        super.changStaticVar();
        System.out.println("Satic is "+staticVar);
        SuperClass.staticVar=2;
        System.out.println("Satic is "+staticVar);
        System.out.println("Satic is "+Army.armyStaticVar);
        
        
        
        
    }
    
    
    
    
    
    

    public void Sub2ClassMethod() {
    
    //    variable =2; variable in super class is accessed here
        System.out.println("Sub2 Class Method");
        //      super.SuperClassMethod();
        //    super.Sub1ClassMethod();


    }
    

    // Multiple Inhertance Faces a Problem with Construcors 
    public static void main(String[] args) {
      //  Sub2Class sc = new Sub2Class("HEy");
        
        
        int[][] array=new int[3][3];
        
        
        
        Sub2Class sc=new Sub2Class();
        
        
        Sub2Class sc2 = sc;

        System.out.println("Hash Code sc1 "
                + sc.hashCode());
        System.out.println("Hash Code sc2 "
                + sc2.hashCode());
        System.out.println("identityHashCode sc1 "
                + Integer.toHexString(System.identityHashCode(sc)));
        System.out.println("identityHashCode sc2 "
                + Integer.toHexString(System.identityHashCode(sc2)));
        Integer str = 2;
        Object str2 = 2;
        Object obj = 8;




        System.out.println("Hash Code Str1 "
                + str.hashCode());
        System.out.println("Hash Code Str2 "
                + str2.hashCode());
        System.out.println("identityHashCode str1 "
                + (System.identityHashCode(str)));
        System.out.println("identityHashCode str2 "
                + (System.identityHashCode(str2)));
        System.out.println(obj);


        //System.out.println("Lookin Str "+System.identityHashCode(str));

        //   sc.Sub1ClassMethod();
        //     sc.SuperClassMethod();
//        sc.Sub2ClassMethod();       //Ok
//        sc.SuperClassMethod();      //Ok
//        sc.Sub1ClassMethod();       //Ok
//        sc.SuperClassMethod();      //  N




        System.out.println(
        new Sub2Class().getVariable());
        new Sub2Class().changSaticVar();
        

        

    }

    @Override
    public Sub1Class testCovariantreturn() {
        return new Sub2Class();
    }
    
    
    
}
