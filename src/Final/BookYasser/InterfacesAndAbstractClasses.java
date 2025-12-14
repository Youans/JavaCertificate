/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Final.BookYasser;

/**
 *
 * @author Youans
 */
public class InterfacesAndAbstractClasses {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
}

interface Convertable {

    int convertToInt();

    char convertToChar();
}

class Q74 {
//http://www.javachamp.com/questions/what-are-the-rules-to-implement-an-interface.xhtml

    class Digit implements Convertable {

        public char convertToChar() {
            return 0;
        }

        public int convertToInt() {
            return 0;
        }
    }

    abstract class Digit2 implements Convertable {
//        int convertToInt();
        // attempt to assign weaker access from public to default
//        char convertToChar();
    }

    abstract class Digit3 implements Convertable {

        public int convertToInt() {
            return 0;
        }
    }

    abstract class Digit4 implements Convertable {

        public int convertToInt() {
            return 0;
        }
//        char convertToChar();// weaker access again
    }

//    class Digit5 implements Convertable {// must implment all interface methods
//
//        int convertToInt() {// weaker access again and again
//            return 0;
//
//        }
    interface Roundable extends Convertable {

        int roundUp();
    }
}
