/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Constructors;

/**
 *
 * @author Youans NOTE TO MY SELF CONSTRUCTORS ARE NEVER INHERTED + OVERIDDEN
 */
public class Son extends Father {
//    Son(){
//        
//        this("Youans");
//                                      // Error Recursive Call to Constructor
//    Son(String str){this();}
//    Son(){ //Error Can't Access although must access the parent private Constructor

    Son() {
        super();
    } //super() is optional

    Son(int x) {
        this();
    } //super() OR this() is optional


    //SubObjects Constructors must calls the parents one by one as a STACK(of constructors) tree OR 
    //the STACK explodes and throws StackOverFlowException
    
    



}
