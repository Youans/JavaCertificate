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
public class Engineer  extends Army{

    //@Override
    //protected String getStr() {
    //    return super.getStr(); OK   :you Can call getStr cause it's a protected method
    
    
    
        //isAccessed()         Compiler error see Next Line
    
    
            //But you can't call isAccessed cause you r in a different package event if your class is inherted from the class where the isAccessed is 
    
    //}
    
    
    
    private boolean isAccessedModifireiesAppliedToLocalVariables()
    {
      //  private boolean test; //Compiler error Illegal Start of exepression Only Final is the one can be used here
      //  final boolean test=true; OK !
        
        return false;
    }
    
}
