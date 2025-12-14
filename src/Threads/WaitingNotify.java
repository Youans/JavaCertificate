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
public class WaitingNotify {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ThreadB t = new ThreadB();
        t.setName("t");
        t.start();
        synchronized (t) {
            try {
                System.out.println("Waiting...."+t.total);
                System.out.println("Current Thread "+Thread.currentThread().getName());
                t.wait();
                System.out.println("Waiting...."+t.total);
            } catch (InterruptedException ex) {
                System.out.println("Interuptted by "+Thread.currentThread().getName());
            }
        }
    }

    static class ThreadB extends Thread {

        int total;

        @Override
        public void run() {
            synchronized (this) {
                for (int i = 0; i < 100; i++) {
                    total += i;
                }
                notify();
                System.out.println("Will excecute before Main thread");
            }
        }
    }
}
