/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Other;

import accessModfiers.Medic;
import newpackage.Army;

/**
 *
 * @author Youans
 */
public class ArrayDeclarion {
    public static void main(String[] args)
    {
        //int[4] arr; Compiler Error:JVM(Java Virtual Machine) Doesn't allow allocation before inistitiaion look next line
        // ******* Important : Arrays in Java are Object 
        final Object str;
        str=new String();
      //  str=new Object(); // Final Makes Object one time Referenced You can't modify Reference to Object after institiation but you can surely
                            //Modify data the Object holds
        final Army army;
        army=new Medic();
    }
    
}
