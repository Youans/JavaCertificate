/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Utils.dateAndNumbers;

import java.text.NumberFormat;

/**
 *
 * @author Youans
 */
public class MyNumberFormat {
    public static void main(String[] args){
    
        float x=12324.12345f;
        
        NumberFormat nf= NumberFormat.getInstance();
        NumberFormat nf2= NumberFormat.getNumberInstance();
        NumberFormat nf3= NumberFormat.getCurrencyInstance();
        
        System.out.println("NumberFormat.getInstance()   :"+nf.format(x)  );
        System.out.println("NumberFormat.getNumberInstance()   :"+nf2.format(x)  );
        System.out.println("NumberFormat.getCurrencyInstance()   :"+nf3.format(x)  );
    }
    
}
