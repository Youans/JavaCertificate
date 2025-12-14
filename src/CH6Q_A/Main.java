/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package CH6Q_A;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Youans
 */
public class Main {

//    public static void main(String[] args) {
//
//        System.out.println("Arg0  " + args[0]);
//
//
//        Scanner scanner = new Scanner(System.in);
//        Pattern pattern = Pattern.compile("\\d*");
//        Matcher matcher = pattern.matcher("ab34ef");
//
////        Matcher m = pattern.matcher();
//        boolean n = false;
//
//        if (n = matcher.find()) {
//            System.out.println("Start  " + matcher.start() + " Group " + matcher.group());
//        }
//    }

    public static void main(String[] args) {
        Pattern p = Pattern.compile(args[0]);
        Matcher m = p.matcher(args[1]);
        boolean b = false;
        while (b = m.find()) {
            System.out.println(m.start() +" >> "+ m.group());
        }
    }
}

//a b 3 4 e f
//^ ^ ^ ^ ^ ^
//0 1 2 3 4 5
//0 1 2 34 4 5