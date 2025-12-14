/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package InhertanceInterfaceAbstract;

/**
 *
 * @author Youans
 */
public abstract class Person implements CarInterface{
     
    abstract public void fly();

    public String live() {
        //You can place non Abstract function in Abstract Class,You make sure that the behaviour of these function is the same for all object extends this 
        // class
        String food = "I have to Eat Food and Drink water in order to live !";
        
        return food;
    }
    
    public String str; //Normal Modifier 
    
    
    
    public void setStr(String str)
    {
        this.str=str;
    }
    public String getStr(){
        return this.str;
    }
//
//    @Override
//    public String getValue() throws NullPointerException {   //Throws NullPointerException as it's You can't Change any of the implmented Method 
                                                                //Except the implmentation
//        throw new UnsupportedOperationException("Not supported yet.");
//    }

  
    
    
    
}
