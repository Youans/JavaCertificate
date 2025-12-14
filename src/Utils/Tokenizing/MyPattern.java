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
public class MyPattern {

    public static void main(String[] args) {

        String str = "1[xX]([0-9a-fA-F])";
        String strFull = "12 0x 0x12 1X124 0xg";
        Pattern pattern = Pattern.compile(str);
        Matcher matcher = pattern.matcher(strFull);
        while (matcher.find()) {

            System.out.println(matcher.start());

        }
        System.out.println("Part 2 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");

        String str2 = "\\d?";
        String strFull2 = "0A 01F 0F 0C 1B 0b";
        Pattern pattern2 = Pattern.compile(str2);
        Matcher matcher2 = pattern2.matcher(strFull2);
        while (matcher2.find()) {

            System.out.println(matcher2.start());

        }
        System.out.println("\n");
                System.out.println("Part 3 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");

        String str3 = "proj([^,])?";
        String strFull3 = "proj.java,,projXXX.java,projYouans.pdf,projection.java";
        
        
        Pattern pattern3 = Pattern.compile(str3);
        Matcher matcher3 = pattern3.matcher(strFull3);
        while (matcher3.find()) {

            System.out.println(matcher3.start());
            System.out.println("Matched  "+matcher3.group());
        }
        System.out.println("\n");
            System.out.println("Part 3 \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        String str4 = ".*xx"; // dot means any char
        String str4$ = ".*?xx"; // 0 or one of any chars before xx (note * the greedy ):D produces : 0 yyxx 4 xyxx
        String strFull4 = "yyxxxyxx";
        
        Pattern pattern4 = Pattern.compile(str);
        Matcher matcher4 = pattern4.matcher(strFull);
        while (matcher4.find()) {

            System.out.println(matcher4.start());
            System.out.println(matcher4.group());
            
        }
         System.out.println("\n");
    }
    
}
