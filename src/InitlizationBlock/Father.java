/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InitlizationBlock;

/**
 *
 * @author Youans
 */
public class Father {
    //static int fatherIndexStatic;
    int fatherIndexInstance;
    static{
        System.out.println("Father Static");
    }
   
    {
        System.out.println("Father Instance");
    }
    
   
     {fatherIndexInstance=3;
         System.out.println("fatherIndex "+fatherIndexInstance);
     }
}

