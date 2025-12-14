/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.Revision;

/**
 *
 * @author Youans
 */
public class Assigments {

    char defaultCharVal;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//        if(args[0]!=null)// exception
//            System.out.println("hi");
        float d = 0xff;
        System.out.println(d);

        //  float f = 23.467890; compiler error possible loss of precision because every float number in java is considered double unless you provide f after number
//        int a = 467891;
//        float d2 = 38888888888888888888888888888888888.8888888888888888888888888888888888888888888888888888888888888f;
//        System.out.println("d2 "+d2);
//        double e = 3.8f;
//        long f = 1000L;
        System.out.println((String) null);// null
        System.out.println(null instanceof Object);// false
        float f = 181990.56F;
        short s = (short) f;
        System.out.println("s  " + s);
        // float ff=23.3; even that will result compiler fails

        int intV = 128;
        byte b = (byte) intV;// ok 

        // byte b2=130;// compiler fails

        byte b2 = (byte) 2000000008;// 
        System.out.println("b2 " + b2);
        byte b3 = 10;
        //b3=b3+10;// Compiler error
        b3 += 10; // ok
        System.out.println("b3 " + b3);
//        The compound assignment operator += lets you add to the value of b, without
//        putting in an explicit cast. In fact, +=, -=, *=, and /= will all put in an implicit cast.
//        
        int a$ = 10;
        int b$ = a$;
        // a$ is in place and b$ is in another place :The a and b
//        variables do not share a single value; they have identical copies
        System.out.println("Char default instance var  " + (int) new Assigments().defaultCharVal);//'\u0000'
        //Legally, you can declare a local
//        variable without initializing it as long as you don't use the variable,
//        void bar() {
//        Foo f = new Foo();
//        doStuff(f);
//          }
//        void doStuff(Foo g) {
//        g.setName("Boo");
//        g = new Foo();
//        }
//        reassigning g does not reassign f!
        int[][] myArray = new int[3][];//ok
//        int[][] myArray = new int[][3];fails
//        int[] z = new int[2];
//        int y = -3;
//        z[y] = 4;
//        Object[] arr=new Object[3] {null, new Object(), new Object()};fails mustn't provide size
        int[] splats;
        int[] dats = new int[4];
        char[] letters = new char[5];
        splats = dats; // OK, dats refers to an int array
//        splats = letters; // NOT OK, letters refers to a char array
        System.out.println("XOR "+(false^true^false));
    }
}
