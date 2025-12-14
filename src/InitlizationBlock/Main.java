/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InitlizationBlock;

/**
 *
 * @author Youans
 */
public class Main {
    static int x;
    int y;
    static{
        System.out.println("Static block to initilize x"); x=55;}
    {y=30;}
    static{
        System.out.println("static block");
    }
    {
        System.out.println("instatnce block");
    }
    
    Main(int n){y=n;}
    Main(){}
    public void func1(){}
    {
        System.out.println("third inistance initlization block ");
    }
    public void func2(){};
    public static void main(String[] args) {
        
      //  System.out.println(Main.x+=45);
        
        
        System.out.println("X is "+
        new Main().x );
        System.out.println("/////////////////////////////");
        System.out.println("Y is "+new Main().y);
        System.out.println("//////////////////////////");
        new Main();
        System.out.println("///////////////////////////");
        new Main(4);
        System.out.println("/////////////////***************/////////////////////");
        new Child();
    }
}
