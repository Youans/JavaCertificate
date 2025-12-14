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
public class AccountDanger implements Runnable {

    /**
     * @param args the command line arguments
     */
    Account account = new Account();

    public static void main(String[] args) {
        AccountDanger ac = new AccountDanger();
        Thread fred = new Thread(ac);
        Thread lucy = new Thread(ac);


        fred.setName("Fred");
        lucy.setName("Lucy");

        fred.start();
        lucy.start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            withdraw(10);
            if (account.getBalance() < 0) {
                System.out.println("account is overdrawn!");
            }
        }
    }

    public synchronized void withdraw(int ammt) {
        if (account.getBalance() >= ammt) {
            System.out.println("Thread   " + Thread.currentThread().getName() + " is going to withdraw currentBalance"+account.getBalance());
            try {
                Thread.sleep(0);
            } catch (InterruptedException ex) {
                Logger.getLogger(AccountDanger.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            account.withdrow(ammt);
            System.out.println(Thread.currentThread().getName()
                    + " completes the withdrawal balance after  "+account.getBalance());

        } else {
            System.out.println("Not enough in account for "
                    + Thread.currentThread().getName()
                    + " to withdraw " + account.getBalance());
        }

    }
}
