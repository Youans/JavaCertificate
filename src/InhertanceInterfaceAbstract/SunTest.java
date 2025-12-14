/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

import java.io.IOException;
import sun.font.EAttribute;






/**
 *
 * @author Man
 */
class Man extends Person {

    @Override
    public void fly() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String live() {
        return "Hello";
    }

    @Override
    public String getValue() throws NullPointerException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(CharSequence csq) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(CharSequence csq, int start, int end) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Appendable append(char c) throws IOException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}

public class SunTest{
//extends Car Error Cann't Inherit from Final SuperClass 
    public static void main(String[] args) {
        //int e#; illegal Identifer '#'
        //int $e or e$  exception for $ it considered as Char
        Man man = new Man();
        SunTest sunTest = new SunTest();

        System.out.println("Test is " + man.getClass().isLocalClass());
        System.out.println("SunTest is " + sunTest.getClass().isLocalClass());
        Car car = new Car();
        car.x = 5;
        
        
        System.out.println("Test StrictFP "+car.getY());
//        System.out.println("Test Normal Y "+car.getNormalY());
        System.out.println("Non Abstract Method in Person Class: "+man.live());
    }


}
