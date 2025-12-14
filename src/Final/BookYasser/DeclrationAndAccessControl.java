/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

/**
 *
 * @author Youans
 */
class DeclrationAndAccessControl {
}

class Q56 {

    static int p = test();

    public static void main(String[] args) {
        System.out.println("p " + p);
    }

    static int test() {
        return 99;
    }
}

class Q60 implements Test4 {// look top class}
//    Test t=new Test() {
//
//        @Override
//        void go() {
//            
//        }
//    }
}

strictfp interface Test4 {

    abstract class Test {

        abstract void go();//http://www.javachamp.com/resources/ebook/java-modifiers-matrix.pdf
    }
}

class Test5 {

    public void go() {
//         interface Strangable{}
    }
}

class Q76 {

    abstract interface Outer2 {

        public static class Angle {
        } // perfectly legal
    }

    abstract interface Outer2C extends Final.BookYasser.Outer2 {

        Final.BookYasser.Outer2.Angle a();

        class B extends Final.BookYasser.Outer2.Angle {
        }
    }
}

class Q77 {//
    //http://www.javachamp.com/questions/extending-java-abstract-class.xhtml

    abstract class A {

        transient int x;
    }

    class B extends A {

        B() {
            super();
        }
    }
}

class Q78 {

    public abstract interface Bouncable {
//        public static transient int d = 3; TRANSIENT NOT ALLOWED IN INTERFACES
    }
}

class Q79 {

    static abstract class Tester {

//        public void test1();
        public final void test2() {
        }

        ;
	public static void test3() {
        }
    ;
//	public abstract static void test4();
//        public abstract final void test5();
}
//http://www.javachamp.com/questions/how-to-declare-java-abstract-method.xhtml
}
class Q80 {

    interface Movable {

        public abstract void m1(); // line 1

        void m2();  // line 2

        public void m3();  // line 3

        abstract void m4();  // line 4
    }

//    class Chair implements Movable {  // line 5 can mark abstract and public on m2 function
//        
//        //http://www.javachamp.com/questions/how-to-implement-an-interface-in-java.xhtml 
//            
//        public void m1() {
//        }  // line 6
//        
//        void m2() {//// should be public 
//        }  // line 7
//    }
}