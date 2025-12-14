/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Random;

/**
 *
 * @author Youans
 */



 public class Car {

    public int x = 2;
    float y;
    protected int variable=5;

    strictfp public float getY() {
        Random rand = new Random();

        y = rand.nextFloat();
        return y;
    }

    public Object getNormalY() throws FileNotFoundException{
        Random rand = new Random();
        y = rand.nextFloat();
        return null;
    }
}
