/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans
 */
public class Main {

  

    public static void main(String[] args) {
        //   privateConstructors c=new privateConstructors(); Can't instantiate Object of Kind privateConstructors cuz it's constructor has private access
        

        privateConstructors.c.accessedMethod();    //Ok static Variable 
        privateConstructors.accessObject().accessedMethod();//Ok static Method

        City giza;
        giza = new City();
        System.out.println("////////////////////");
        giza = new City(1);
        System.out.println("////////////////////");
        giza = new City(1, 2);

        // City cairo=new City(null);
        //   City omranya=new Destrict();
        try {
            Son son = new Son();
        } catch (Exception ex) {
            System.out.println("ex  " + ex.getMessage());

        }



    }
}
