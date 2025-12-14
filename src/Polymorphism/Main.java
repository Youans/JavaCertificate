/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Polymorphism;

import java.util.Scanner;

/**
 *
 * @author Youans
 */
public class Main {
    public static void main(String[] args){
        Vehicle v=new Car();
        v.getVehicle(); //Ok Only Vehicle can access
        System.out.println("Test "+v.getClass().getName() ); //Class Car here
        Car car=new Mercedes();
        car.myMerciedesCar();   //It will use the subClass overriden Method Edition 
        
        
        Mercedes mercedes=new Mercedes();
        Object object=mercedes;
        System.out.println(object.toString());  //will use the modefied subClass overriden Method Edition
        
        
        Designable d=new BMW();
        d.giveColor();
       // d=(Designable) new Car();
        //System.out.println("Test "+d.getClass().getName());
        
        //Vehicle[] v1 = null;
        //v1[0]=new Car();
        //v1[1]=new Mercedes();
        
        //Car cc=(Car) v1[0];
        Car car2=new BMW();
        car2.getCar();
        
        
        
        
        
//        Scanner sc=new Scanner(System.in);
//        //char ch;
//        String str=sc.next();
//        if("+".equals(str))
//        {}
        
       
        System.out.println("/////////////////");
        Vehicle vehicle=new Car();
        System.out.println(
        vehicle.str);
          System.out.println(
        new Car().str);
    }
}
