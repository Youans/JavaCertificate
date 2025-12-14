/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package IO.Console;

import java.io.Console;

/**
 *
 * @author Youans
 */
public class ConsoleTest {

    public static void main(String[] args) {
        Console console = System.console();
        char[] pw;
        pw = console.readPassword("%s", "pw: "); // returns char[] otherwise will fail
        for (char ch : pw) {
            console.format("%C ", ch);
        }
        console.format("\n");
        MyUtility mu=new MyUtility();
        while(true){
            String name=console.readLine("%s","input?: ");
            console.format("output: %s \n, ", mu.doStuff(name));

            
        
        }
    }
}
