/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

/**
 *
 * @author Youans
 */
public class Army {
    public static int armyStaticVar;
    protected String getStr()
    {
        return "Youans";
    }
    boolean isAccessed(){
    
    return true;
    }
    
    public final void canOverride()
    {
        System.out.println("Hello You Can't Override this method in Another class");
    }
    
    
    
    
    
}
