/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Utils.Tokenizing;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Youans
 */
public class Regex {

    public static void main(String[] args) {
        Pattern p = Pattern.compile(args[0]);
        Matcher m = p.matcher(args[1]);
        System.out.println("Pattern is " + m.pattern());
        while (m.find()) {
            System.out.println(m.start() + " " + m.group());
        }
    }
}