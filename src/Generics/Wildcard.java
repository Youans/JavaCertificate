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
public class Wildcard {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        
        
        List<Dog> dogs = new ArrayList<Dog>();
        List<Animal> animals = new ArrayList<Animal>();
        List<Integer> integers=new ArrayList<Integer>();
        //////////////////////// addTOList
        // addToList(dogs);  Compilation fails Compiler won't you let do something like that cuz if that passed you can add any objects on It then won't achieve the logic that dogs is list have only dogs
        addListExtendsParent(dogs); // addListExtendsParent *ReadOnly  // fine compilation since function accepts List<? extends Animal> anything that extends Animal but again you aren't guarnteed for adding so any add will fail compilation
        
        addListExtendsParent(animals);
        ////////////////////////





//        addListExtendsParent(dogs);
//        acceptListOfDogOrListOfSuperDogClass_EGAnimal_(dogs);
//        acceptListOfDogOrListOfSuperDogClass_EGAnimal_(animals);
//        addToList(animals);
//        addToList(integers);
//        
        go(new ArrayList<String>());
//        System.out.println("Rand   "+rand.nextInt()*5);
//        System.out.println("Rand   "+rand.nextInt()*5);
//        System.out.println("Rand   "+rand.nextInt(5));
        
    }
    
    public static void acceptListOfDogOrListOfSuperDogClass_EGAnimal_(List<? super Dog> list) { // the longest function name I ever name
        list.add(new Dog());
        // list.add(new Animal()); Error Reason that while dog can be animal, animal can't be dog (except of Polimorphism)  yes genric list of animal can be passed but 
        // that list are concidered to accept Dog the ? modifier made that clear I accept list of dogs or super dogs BUT WILL CONTAIN DOGS ONLY

    }
    
    public static void addListExtendsParent(List<? extends Animal> list) {// Read Only
        System.out.println("addListExtendsParent " + list.getClass());
        
    }
    
    public void addListAcceptAnyThing(List<?> list) {
    }
    // Identical

    public void addListacceptAnything(List<? extends Object> list) {
    }
    
    public static void addToList(List<Object> animals) {
        animals.add(new Dog());
        animals.add(new Cat());
        System.out.println("Dog  " + animals.get(1));
        int x = 2;
        System.out.println("ss" + -x);
    }
    public  static <E extends Object> void go(List<E> list){
    }
}
