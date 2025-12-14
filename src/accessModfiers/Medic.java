/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package accessModfiers;

import sun.net.www.content.audio.x_aiff;

/**
 *
 * @author Youans
 */
public class Medic extends Solder{


    public void testProtected()
    {
        Solder solder=new Solder();
       // System.out.println(
     //   solder.getStr());
    }
        public void funcChild(){}
    
    static public void main(String[] s)
    {
        Medic medic= new Medic();
        System.out.println(  medic.getStr());
        medic.testProtected();
    }
    
    

    
    
    
}
