/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Threads.Syncronization;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class Append100Letter extends Thread {

    StringBuffer sb;

    public Append100Letter(String sb) {
        this.sb = new StringBuffer(sb);
    }

    @Override
    public void run() {
       // synchronized (this) {

            for (int i = 0; i < 10; i++) {
                sb.append(sb.charAt(0));
            }

            System.out.println(sb);
            System.out.println(Thread.currentThread().getName());
        //}

    }

    public static void main(String[] args) {

        String ch = "A";
        Append100Letter t1 = new Append100Letter(ch);
        Append100Letter t2 = new Append100Letter("B");
        Append100Letter t3 = new Append100Letter("C");
        ////////////////////
        t1.setName("t1");
        t2.setName("t2");
        t3.setName("t3");

        t1.start();
        t2.start();
        t3.start();
        try {
            t2.join();
        } catch (InterruptedException ex) {
            Logger.getLogger(Append100Letter.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
