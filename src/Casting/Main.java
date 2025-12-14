/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Casting;

/**
 *
 * @author Youans
 */
//Downcasting isn't allowed in Java it throws ClassCastException at runtime Except in Specfic Cases
//When you cast a prent object [refers to object of child type] to the same another child reference
//http://stackoverflow.com/questions/380813/downcasting-in-java

//Object o = "a String";
//String s = (String) o; // this will work, since o references a String

//UpCasting you cast subtype object to parent refence it's OK Since the subtype Object isA parent type refrence


// Object o=(Object) str;


public class Main {

    public static void main(String[] args) {
        Animal animals[] = {new Animal(), new Dog(), new Animal()};

        for (Animal a : animals) {
            System.out.println("Rsult : " + a.makeNoise());

            if (a instanceof Dog) {
                Dog dog = (Dog) a;
                System.out.println("Play Dead" + dog.PlayDead());
            }
        }

        Dog dog = new Dog();
        Animal laky = (Animal) dog;
        Animal max = dog;

        System.out.println(
                laky.makeNoise());
        System.out.println(
                max.makeNoise());

        Animal madqskar = new Animal();
        try {
            Dog myDog = (Dog) madqskar;
            System.out.println(myDog.makeNoise());
        } catch (ClassCastException cce) {
        }

        //VI: the useful of up casting you specify a reference that can refer to object that can
        //use the parent intance method 
        // that is'nt overriden in the child class + the child overriden methods 
        Cow cow = new Cow();

//        Movabl move=cow;
//        move.getLegs();
//        Movabl move2 = null;
//        Cow cow2=(Cow) move2;
//        cow2.getLegs();
////////////////////////////////////// Crazy Code
        Dog dogy = new Dog();
        Cat catty = new Cat();
        try {

            catty = ((Cat) ((Animal) dogy));
            catty.makeNoise();
        } catch (NullPointerException ex){
          System.out.println(ex.getMessage());
        }
            
            
            catch(ClassCastException ex) {
            //Class Cast Exception caught casted dogy can't casted to cat [Animal dogy can't casted to Cat cuz not every animal is a cat :)]
            System.out.println(ex.getMessage());
        }


//
//        Animal any = new Animal();
//        Cat cat4 = (Cat) any;
//
//
//
//        Animal animal = new Cat();
//        ((Cat) animal).play();
//        //      methodAfterMain(); 


        System.out.println("///////// Latest //////////////");

        Animal animal3=new Cat();
            
        Cat cat5=(Cat) animal3;
        
        System.out.println(animal3.makeNoise());
        cat5.play();
        
       Animal muAnimal=(Animal)cat5;



    }

    public void methodAfterMain() {
        System.out.println("Found!");
    }
}
