/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Threads;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class First extends Thread{

    /**
     * @param args the command line arguments
     */
    
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println((((i+1)%10==0)?"Hey 10":i+1)+Thread.currentThread().getName());
            //try {
                Thread.yield();
            //} catch (InterruptedException ex) {
              //  System.out.println("Exception "+ex.getMessage());
            //}
        }
        
        
    }

    
    public static void main(String[] args) {
        new First().start();
        First youans=new First();
        First monty=new First();
        First bomba=new First();
        youans.setName("Youans");
        monty.setName("Monty");
        bomba.setName("Bomba");
        
        youans.setPriority(MAX_PRIORITY);
        youans.start();
        
        monty.start();
        bomba.start();
        
        
    }
}
