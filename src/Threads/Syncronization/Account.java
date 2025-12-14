/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Threads.Syncronization;

/**
 *
 * @author Youans
 */
public class Account {

    private int balance = 50;

    public int getBalance() {
        return balance;
    }

    public void withdrow(int amount) {
        balance -= amount;


    }
}
