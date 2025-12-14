/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author Youans
 */
public class MyPriorityQueue {
    
    public static void main(String[] args) {
        int[] a = {3, 4, 5, 9, 1, 2};
        
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        for (int x : a) {
            
            pq.offer(x);
        }   
        for (int x : a) {
            System.out.println("Queue " + pq.poll());
        }
        System.out.println("Size " + pq.size());
        CompetetorImpl ci = new CompetetorImpl();
        PriorityQueue<Integer> pq2 = new PriorityQueue<Integer>(10, ci);
        for (int x : a) {
            pq2.offer(x);
        }
        for (int x : a) {
            System.out.println("WIth poll " + pq2.peek());
        }
        System.out.println("PQ2 size "+pq2.size());
        
        int y=pq2.poll();
        System.out.println("Polled Element "+y);
         System.out.println("PQ2 size "+pq2.size());
        
        
         
         /////////////////
         PriorityQueue<String> pqS=new PriorityQueue<String>(5,null);
         
         pqS.add("a");
         pqS.add("d");
         pqS.offer("y");
         pqS.add("c");
//         pqS.remove("1");
         pqS.add("n");
         System.out.println("pqS  "+pqS.poll()+pqS.poll()+pqS.poll());
         
         
    }
    
    static class CompetetorImpl implements Comparator<Integer> {
        
        @Override
        public int compare(Integer o1, Integer o2) {
            return o2 - o1;
        }
    }
}
