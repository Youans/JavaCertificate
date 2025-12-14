/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InnerClasses;

import InnerClasses.Start;
import InnerClasses.Start.InnerClass;

/**
 * @param args the command line arguments
 */
class innerClass {

    public static void main(String[] args) {
        Start.InnerClass s=new Start().new InnerClass();
        s.seeOuter();
    }
}
