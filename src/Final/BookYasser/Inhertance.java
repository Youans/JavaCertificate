/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

/**
 *
 * @author Youans
 */
public class Inhertance {
}

class Q105 {
//"extends" comes before "implements"
}

class Q106 {

    class Creature {

        String getName() {

            return "Creature";

        }
    }

    class Bird extends Creature {

        String getName() {

            return "Bird";

        }
    }

    class Falcon extends Bird {

        String getName() {

            return "Falcon";

        }
    }
}

class Tester {

    public static Q106.Bird getIt(Q106.Creature c) {

        System.out.println(c.getName());

        return (Q106.Bird) c;

    }

    public static void main(String[] args) {
        Q106.Creature c = new Q106().new Bird();
//        getIt(new Q106().new Falcon()); ok
        //   getIt(new Q106().new Creature()); runtime excpetion class cast exception

//        getIt(new Object());// compile fails
        //getIt(new Q106().new Falcon());  ok
    }
}

class Q110 {
//????????????????????????????????????????????????? 
//Instanceof test can be done with interfaces which are not implemented by the classes.
//The reason being any class can implement any interface which are from any inheritance tree.
//So the compiler has no way to check whether the instanceof test will pass or fail for the said interface.
//
//So the compiler ignores the instanceof test as far as interface is concerned 
//but at runtime the JVM makes a proper check and return true if the test passes and false if it doesn't pass the test.


    public static void main(String[] args) {
        Food food = new Food();
        Meat meat = new Meat();
        Gum gum = new Gum();
        System.out.print(food instanceof Eatable);// any interface will work
        System.out.print(meat instanceof Food);
//        System.out.print(gum instanceof Food);
//        Compilation error because of "gum instanceof Food"
//        The operands of instanceof must be in the same inheritance tree.
        System.out.print(gum instanceof Chewable);
    }

    static interface Chewable {
    }

    static interface Eatable extends Chewable {
    }

    static class Food implements Chewable {
    }

    static class Meat extends Food {
    }

    static class Gum implements Chewable {
    }
}

 class Q111 {

    static class Creature {
    }

    static class Bird extends Creature {
    }

    static class Falcon extends Bird {
    }

    public static void main(String[] args) {

        Creature c1 = new Creature();

        Creature c2 = new Bird();



//        Bird b1 = (Bird) c1; // Line 1//java.lang.ClassCastException

//        Bird b2 = (Falcon) c2; // Line 2java.lang.ClassCastException

//        Bird b3 = c2; // Line 3 compile fails

//        Bird b4 = new Falcon(); // Line 4 

//        Bird b5 = (Bird) new Creature(); // Line 5java.lang.ClassCastException

//        Falcon f1 = b4; // Line 6 compile fails

    }
}