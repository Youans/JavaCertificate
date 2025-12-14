/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections;

/**
 *
 * @author Youans
 */
public class Dog {

    String name;

    public Dog(String name) {
        this.name=name;
    }

    @Override
    public int hashCode() {
        return this.name.length();
    }
    
    @Override
    public boolean equals(Object obj) {
        return (obj instanceof Dog && ((Dog) obj).name == name);
    }
}
