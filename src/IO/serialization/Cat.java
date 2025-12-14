/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package IO.serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class Cat extends Collar implements Serializable {

    int x;
 String str;
 transient Collar c;
    public static void main(String[] args) {
        try {
            Cat cat = new Cat();
            cat.x = 2;
            cat.y = 5;
           cat.str="Hello";
           cat.c=new Collar(7);
            FileOutputStream fis = new FileOutputStream("testSer.ser");
            ObjectOutputStream os = new ObjectOutputStream(fis);
            os.writeObject(cat);
            
            os.close();


        } catch (FileNotFoundException ex) {
            Logger.getLogger(Cat.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Cat.class.getName()).log(Level.SEVERE, null, ex);
        }


        try {
            FileInputStream fis = new FileInputStream("testSer.ser");
            ObjectInputStream os = new ObjectInputStream(fis);
            Cat c = (Cat) os.readObject();
            os.close();

            System.out.println("Cat x  " + c.x + " y  " + c.y+" str   "+c.str+ "  collar "+c.c);
        } catch (Exception e) {
            System.out.println("Exception "+e.getMessage());
        }
      //  public void writeObject(){}


    }
}
// if class A has instance var of class B then class B must be serialized 
// if Not will throw nonSerialzableEx

// if Class A implments Serialazble extends class B which don't implment serial... when deserializing A object 
// all B instance will be given its initial values 'VIN: THE SUPER CONSTRUCTOR WILL RUN' 
