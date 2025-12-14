/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Arrays;

/**
 *
 * @author Youans
 */
public class Arrays {

    public static void main(String[] args) {
        int[] array = new int[3];
        char[] chars2=new char[6];
        char[] chars;
        chars=chars2;
        
        chars2[0]='a';
        int[][] arr={{3,4},{2,6,5}};
        
        int [][] arr2=arr;
        arr2[0][0]=1;
        
        System.out.println("Cheacking "+arr[0][0]);
        
    



    }
}
