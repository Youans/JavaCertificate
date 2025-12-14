/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Operators;

import javax.naming.BinaryRefAddr;

/**
 *
 * @author Youans
 */
public class IncrmentDecrement {

    public static void main(String[] args) {
        System.out.println(1%10);
        int x = 2;
        int y = 5;

        if (x++ == y-- || x++ == y ? false : (x > 10) ? false : (x > 2) ? true : true) {
            System.out.println("true");
        }


        int min = 11;
        int max = 10;
        String str = min > 0 ? (min < max) ? "min>0 And < Max" : "min>0 And>Max" : "min<zero";

        
                
        
        int m=0;
        if(++m>0 | ++m>0)
            System.out.println("M is "+m);
        if(!(1==new Object()))
            System.out.println("can be");
        
        
        System.out.println(str);
        System.out.println(Integer.toString(5, 2));
        byte n = 3 | 4;
        System.out.println("/////////////////////");
        System.out.println(Integer.toBinaryString(50));
        int cc=50|51;
        System.out.println(cc);
        //System.out.println(getBinary());

        

    }

    public static int getBinary(int binary) {
        
        
        
        int radix=1;
        int num=0;
        int finalNum=0;
        int rad;
        while (binary>=1) {
            rad=binary%10;
            binary/=10;
          
             radix=(int)Math.pow(2, num++);
            finalNum+=rad*radix;
        }
            return finalNum;
        }
    }

    


    
    

