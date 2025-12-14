/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package IO;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Youans
 */
public class FileIO {

    public static void main(String[] args) {
        File file = new File("today_is_wonderful.txt");

        if (!file.exists()) {
            try {
                file.createNewFile();
                doWithFileWriter(file);
                
            } catch (IOException ex) {
                Logger.getLogger(FileIO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        doWithFileWriter(file);

    }

    private static void doWithFileWriter(File file) {
        try {
            FileReader reader = new FileReader(file);
            BufferedReader buffReader = new BufferedReader(reader);
            String line;
            while((line=buffReader.readLine())!=null)
            System.out.println("Reading form file " + file.getName() + "   :" + line);

        } catch (IOException ex) {
            Logger.getLogger(FileIO.class.getName()).log(Level.SEVERE, null, ex);
        }


    }
}
