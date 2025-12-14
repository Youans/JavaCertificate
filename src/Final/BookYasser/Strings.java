/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Youans
 */
public class Strings {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String s = "Hi Java, I'm Youans";
        for (String token : s.split("\\s")) {// searches for spaces and back it up into array of strings if there aren't any it will back the count the whole string as one token

            System.out.println(token);
//            Hi
//            Java,
//            I'm
//            Youans
        }
        for (String token : s.split("//s")) {
            System.out.println(token);
            //Hi Java, I'm Youans
            // even if there aren't spaces cuz //s is searching for words even one char

        }
    }
}

class Q2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner("javachamp 2009, true 239 1.4");
        while (sc.hasNext()) {
            if (sc.hasNextBoolean()) {
                System.out.println("Boolean " + sc.match().group());
            }
            if (sc.hasNextInt()) {
                System.out.println("Int " + sc.match().group());
            }

            if (sc.hasNextDouble()) {
                System.out.println("Double " + sc.match().group());
            }
//            if (sc.hasNextLong()) {
//                System.out.println("Long "+sc.match().group());// matches the biggest integer numbers
//            }

            sc.next();
            // prints BooleanIntDoubleDouble
            //cuz it won't count 2009, as number because of comma
            // double double because 239 can concidered as double value same with float
        }
    }
}

class Q3 {

    public static void main(String[] args) {
        String s = null;
        StringBuffer sb = null;
        s.toString();
        sb.toString();
        ////////////
        s.trim();
        sb.trimToSize();
        //////////
        sb.append("");
        ///////
        s.length();
        sb.length();

    }
}

class Q4 {

    public static void main(String[] args) {

        String s = "Test"; // puts Test into pool
        String s2 = "Test";
        System.out.println("s==s2 " + (s == s2)); // create new Object Test and put it into Pool
        System.out.println("s==new String(s) " + (new String(s) == s));
        System.out.println("Hi==Hi " + ("Hi" == "Hi"));
        boolean stmt2 = new String("champ") == "champ";
        System.out.println("Champ  " + stmt2);
        boolean stmt3 = new String("champ") == new String("champ");
        System.out.println("Champ stmt3 " + stmt3);

    }
    int x = 2;

    class Inner {

        int x = 1;

        class Inner2 {

            void sayHi() {
                System.out.println("Hi" + x);
            }
        }
    }
}

class Q5 {

    public static void main(String[] args) {
        StringBuffer buffer1 = new StringBuffer("javachamp");
        StringBuffer buffer2 = new StringBuffer(buffer1);// false
        //StringBuffer buffer2 = buffer1;// true

        if (buffer1.equals(buffer2)) {
            System.out.println("true");
        } else {

            System.out.println("false");
        }
    }
}

class Q6 {

    public static void main(String[] assa) {

        StringBuilder sb = new StringBuilder("java");
        StringBuilder sb2 = new StringBuilder("java");
        String s = sb2.toString();
        System.out.println("sb.equals(s2) " + (sb.equals(sb2)));
        System.out.println("sb.equals(s) ");

        StringBuilder sb3 = new StringBuilder();
        // sb3.append("HI");// sb3 HI
        // sb3.toString().concat("HI") sb3  // because concat will retrun the appended string also remember SringBuilder doessn't have concat
        System.out.println("sb3  " + sb3.toString());


    }
}

class Q7 {

    public static void main(String[] arsg) {


        Pattern p = Pattern.compile("[a-f]\\d+");
        Matcher m = p.matcher("ab34ef0");
        while (m.find()) {
            System.out.println(m.start() + " " + m.group());
        }

    }
}

class Q8 {

    public static void main(String[] aasd) {
//            Pattern.compile(null)
//            Pattern.matches(null, null);
// toString inhirted from Object
    }
}

class Q9 {

    public static void main(String args[]) {
        String stmt = null;
        System.out.print(null + stmt);
        System.out.print(stmt + null);//nullnullnullnull
    }
}

class Q10 {

    Q10() throws IOException {
    }

    public static void main(String[] args) {
        boolean stmt1 = "champ" == "champ";
        boolean stmt2 = new String("champ").equals(new String("champ"));
        boolean stmt3 = "champ".toString() == "champ";
        System.out.println(stmt1 && stmt2 && stmt3);
    }

    class Q11 extends Q10 {

        public Q11() throws IOException {// watch can't use try here since super must be first statmetn
            super();
        }
    }
}