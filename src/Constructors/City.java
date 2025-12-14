/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans
 */
public class City extends Country {
   
     int x=1;
    public City() {
        super(1);
        System.out.println("City()");
    }

    public City(int x) {
        this();
        System.out.println("City(int x)");
    }

    public City(int x, int y) {
        this(1);
        System.out.println("City(int x,int y)");
    }
    public City(String name)
    {
        this();
        getName();
        
    }
    //public City(long l){}
    public void getName(){
        System.out.println("Parent value is "+x);
    }

}
