/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package IO.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class ManualSerialization {
    // Objective is store Collar y value in order to reconstruct an object of this value

    public static void main(String[] ssss) {
        Dog d = new Dog();
        d.z=21;
        try {
            FileOutputStream fos = new FileOutputStream("testSer2.ser");
            FileInputStream fis = new FileInputStream("testSer2.ser");
            writeObject(new ObjectOutputStream(fos), d);
            readObject(new ObjectInputStream(fis));
        } catch (Exception ex) {
            Logger.getLogger(ManualSerialization.class.getName()).log(Level.SEVERE, null, ex);
        }



    }

    public static void writeObject(ObjectOutputStream os, Object o) {
        try {
            //os.defaultWriteObject();
            Dog d = (Dog) o;
            os.writeInt(d.c.y);
            os.writeObject(d);
        } catch (IOException ex) {
            Logger.getLogger(ManualSerialization.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Exception   "+ex.getMessage());
        }

    }

    public static void readObject(ObjectInputStream os) {
                try {
            //os.defaultWriteObject(); ??
            int y=os.readInt();
                    System.out.println("int readed "+y);
           Dog d=(Dog) os.readObject();
                    System.out.println("Dog readed "+d.z);
        } catch (IOException ex) {
            System.out.println("Exception   "+ex.getMessage());
            Logger.getLogger(ManualSerialization.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            System.out.println("Exception   "+ex.getMessage());
            Logger.getLogger(ManualSerialization.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
