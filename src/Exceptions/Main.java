/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Exceptions;

import java.util.Scanner;

/**
 *
 * @author Youans
 */
public class Main
{
//    public Main(float x){
//        x= 3.2f;
//    }
//    public Main(){}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        
        //this program requires two arguments on the command line
    
            //convert strings to numbers
//            float a = (Float.valueOf(args[0]) ).floatValue();
//            float b = (Float.valueOf(args[1]) ).floatValue();
//            //do some arithmetic 
//            System.out.println("a + b = " + (a + b) );
//            System.out.println("a - b = " + (a - b) );
//            System.out.println("a * b = " + (a * b) );
//            System.out.println("a / b = " + (a / b) );
//            System.out.println("a % b = " + (a % b) );
            for(String s:args)
            System.out.println(s);
       // } else {
            System.out.println("This program requires two command-line arguments.");
       // }
    }
}
