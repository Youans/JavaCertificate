/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Generics;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Youans
 */
public class MainAnimal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       List<Animal> animals=new ArrayList<Animal>();
       animals.add(new Dog());
       
        animals.get(0).getAnimalName();
    }
}
