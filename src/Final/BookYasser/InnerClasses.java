/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

/**
 *
 * @author Youans
 */
public class InnerClasses {
}

class Q1 {

    static class AirJet {

        public static void main(String[] args) {



            // instantiation 1

            Engine engine1 = new AirJet().new Engine();



            // instantiation 2

            AirJet.Engine engine2 = new AirJet().new Engine();



            // instantiation 3

            AirJet airjet = new AirJet();

            Engine engine3 = airjet.new Engine();

            // instantiation 4

            //   Engine engine4 = new Engine();

        }
        String helloWorld;

        private class Engine {
        }
    }
}

class A {

    static class B {

        int i = 10;
    };
}

class Test {

    public static void main(String[] args) {
        //   A.B ob = new A().new B(); compile error 
        A.B ob = new A.B();
        System.out.println(ob.i);
    }
}

class Q11 {

    public void doStaff(int speed) {
        final int x = 11;
        class innerFunc {

            void doStaff(int x) {
                //  System.out.println("x*speed"+ (x*speed)); compiler error An inner class defined inside a method cannot access the method local variables unless these local variables are final
            }
        }
    }
}

class Q12 {

    public static void main(String[] args) {
//    boolean b=false;
//           while(false){}// unreachable statment
    }
}

class Q13 {

    public static void main(String[] args) {
        long v = 1;
//        switch(v){}// compiler error

        Integer i = 1;

        byte x = 1;
        short j = 1;
        switch (i) {
            case 1:
                System.out.println("Hi");
        }// fine autoboxing
        switch (x) {
            case 1:
                System.out.println("Hi");
        }// fine autoboxing
        switch (j) {
            case 32767:
                System.out.println("Hi");
        }// fine autoboxing

    }
}

class Q14 {

    public static void main(String[] asf) {
        if (true) {

            if (false) {
            } else {
            }

        } else {

            if (true) {
            }

        }
    }
}

class Q15 {

    public static void main(String[] args) {
        boolean flag = false;
        int x = 0;
        do {
            x++;
        } while (flag = !flag);
        System.out.println(x);
    }
}

class Q16 {

    public static void main(String arg[]) {

        final Integer a = 10;

        int b = 2;

        switch (b) {

            case 1:
                System.out.println("1");

                break;

            case 2:
                System.out.println("2");

                break;

//            case a:
//                System.out.println("3");// Compiler error : consatnt expression required
//
//                break;
//Note: The concept of compile time constant.
//1. It can be a literal.
//
//2. If it is local variable it should be "final"
//
//3.If it is a member variable it should be "final" and "static".
        }

    }
}

class Test2 {

    public static void main(String... args) {
        //compile time constant.
        int a = 1;

        final char c = '1';
        final short s = 1;
        final int x = 1;
        final byte b = 1;
        switch (1) {
            case c:
                System.out.println("Char");
                break;
            case s:
                System.out.println("short");
                break;
//            case x: System.out.println("int");// Compiler error compiler already know b and x values then it will say duplicate case label
//            case b: System.out.println("byte");

        }
    }
}

class Q17 {

    public static void main(String... s) {

        char c = 'a';



        switch (c) {

            case 'a': {

                System.out.println("a");

                break;

            }



//            case 97: {// duplicate case
//
//                System.out.println("(int)a");
//
//                break;
//
//            }

        }

    }
}

class Q18 {

    public static void main(String args[]) {

        int a = 15;

        outside:
        for (int i = 0; i < 3; i++) {// line 4

            inside:
            System.out.println("Hi");
            for (int j = 1; j < 3; j++) {
                System.out.println("j " + j);
                if (a > 5) {
//                    continue inside;//line 8 Compiler error since inside not a loop label because of the System.out stmt 
                }
                break outside; // line 9

            }

        }
        System.out.println("////////////");
        inside:
        for (int j = 1; j < 3; j++) {
            System.out.println("j " + j);
            if (true) {
                continue inside;//1 2 same as coninue
            }
        }

    }
}

class Outer {

    protected class Inner {
    }
}

class Test6 extends Outer {

    class Inner2 extends Inner {
    }
}

abstract interface Outer2 {

    public static  class Angle {
    } // perfectly legal
}
abstract interface  Outer2C extends Outer2{
    Outer2.Angle a();
    class B extends Angle{
    }
}
