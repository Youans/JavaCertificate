/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Youans
 */
public class Operators {

    public static void main(String... aa) {
    }
}

class Q135 {

    public static void main(String... aa) {
        Tester val = null;
        if (val != null);
        val.toString();// NPE will be 
    }
}

class Q136 {

    int i = 1;
    Integer[] arr = {0, 1, 2};
    int z = 0;
//    arr[i]=z=++i;??? strange//http://www.javachamp.com/questions/arrays-aslist.xhtml
}

class Q144 {

    static int i;

    private static int increment(int i) {
        return i++;
    }

    public Q144() {
        i = 1;
    }

    public static void main(String[] args) {
        System.out.print(i);
        System.out.print(i = increment(i));

    }
}

class Q145 {

    public static void main(String[] arg) {
        int i = 1;
        int[] arr = {0, 1, 2};
        int z = 0;
        arr[i] = z = ++i;
        //    List<Integer> li = Arrays.asList(arr); fails
//        System.out.println(li + "#" + z);
//        It is because the argument passed to the Arrays.asList() is an array of primitives, which is an Object. Therefore the Arrays.asList() signature:
//
//public static <T> List<T> asList(T... a)
//
//treats the int[] as a single Object which results in:
//
//public static <int[]> List<int[]> asList(int[]... a)
    }
}

class Q148 {

    public static void main(String args[]) {

        int k = 12;

        k /= --k; 

        System.out.println(k);//1

        k *= k*k++;
        // what happens here is so tricky
        // the compiler see k=k*k++;
        // then it will see : k=1*1; but before setting k with 1 value the k++ executes then k=1*2 k=2 then the first equation executes k=1*1 
        
        System.out.println(k);//2 http://www.javachamp.com/questions/java-compound-operator.xhtml

        k *= ++k;//6
        // 

        System.out.println(k);
        int n=0;
        
        System.out.println("N "+(n++ + n++));
        System.out.println("N "+n);
    }
}