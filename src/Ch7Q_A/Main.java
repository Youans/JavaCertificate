/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Ch7Q_A;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/**
 *
 * @author Youans
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        LinkedHashSet<Turtle> t = new LinkedHashSet<Turtle>();
        t.add(new Turtle(1));
        t.add(new Turtle(2));
        t.add(new Turtle(1));
        System.out.println("TSize  " + t.size());
    }
}

class Turtle {

    int size;

    public Turtle(int s) {
        size = s;
    }

    public boolean equals(Object o) {
        return (this.size == ((Turtle) o).size);
    }
    public int hashCode() { return size/5; }
}
