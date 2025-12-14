/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Literals;

/**
 *
 * @author Youans
 */
public class Literals_Variables {
    public static void main(String[] args){
       byte x=3;
       byte y=5;
       x=(byte) (x+y);
       int c=0Xff;
        System.out.println("C is "+c);
        
        byte b=3;
         b=(byte) (b+7); //Actually this requires Explicit Casting since 7 is int
         b+=7;           //+= , *= ... opertaors does an implicit Cast during runtime
         
         
         int[] arr=new int[10];
         for (int i = 0; i < arr.length; i++) {
             System.out.println("Array["+(i+1)+"]    "+arr[i]);            
        
         int m;
            // System.out.println("M is "+m);
         new Literals_Variables().getNumber();
         
         }
         String str1="Hi";
         String str2="Hi2";
         str1=str2;
         str1=str1.replace('H','b');
         System.out.println("Str1 "+str1+" Str2  "+str2 ); //Output:str1 hi2 str2 null :every reference is alone copy
         
         
    }
    public void getNumber(){
       // String str;
        int x=1;
        if(true){x=3;}
        int y=x;
        System.out.println("y is "+y);
        //System.out.println("Str "+str); //Error: Variable Str may haven't been initilized 
    }
}
