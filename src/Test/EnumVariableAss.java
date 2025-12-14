/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import java.util.Date;

/**
 *
 * @author Youans
 */
public class EnumVariableAss {
    
    
    
    
    public enum Colors{
        RED,BLACK
    }
    public static void main(String[] args){
        Colors c=Colors.BLACK;
        Colors c1=Colors.BLACK;
        
        
        System.out.println(c==c1);
        
       
        String str="hi";
        Object obj=str;
        Object obj2=new String();
        
        
        str=(String) obj2;
        System.out.println(str);
        
        String string="";
        string+=4;
        string+=true;
        string+=new Date();
        string+=4.4;
        System.out.println(string);
        
    }
}
