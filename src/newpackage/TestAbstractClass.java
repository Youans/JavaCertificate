/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

import java.io.IOException;
import InhertanceInterfaceAbstract.Person;

/**
 *
 * @author Youans
 */
public class TestAbstractClass extends Person{

    @Override
    public void fly() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String getStr() {
        return super.getStr();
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
    public static void main(String[] sss)
    {
        TestAbstractClass abstractClass=new TestAbstractClass();
        System.out.println(
        abstractClass.getStr());
        abstractClass.setStr("Hi");
        abstractClass.setStr("ss");
               
    }
    
}
