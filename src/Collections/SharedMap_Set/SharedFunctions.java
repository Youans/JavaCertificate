/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Collections.SharedMap_Set;

import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author Youans
 */
public class SharedFunctions {

    static TreeMap<Integer, Integer> treeMap = null;
    static TreeSet<Integer> treeSet;

    public static void main(String[] args) {

        goMain();
        System.out.println("///////////////////////////////////////");
        inclusiveOrExclusive();
                System.out.println("///////////////////////////////////////");
        pollFirst();
        
    }

    public static void goMain() {

        try {
            treeSet = new TreeSet<Integer>();
            treeSet.add(1);
            treeSet.add(2);
            treeSet.add(3);
            treeSet.add(4);
            treeSet.add(4);
            treeSet.add(5);
            treeSet.add(6);
            treeSet.add(6);
            treeSet.add(7);

            SortedSet<Integer> subTree = treeSet.subSet(4, 10);

            System.out.println("SubTree  " + subTree);// 4 5 6 set removes duplications 
            treeMap = new TreeMap<Integer, Integer>();
            treeMap.put(1, 1);
            treeMap.put(2, 2);
            treeMap.put(3, 3);
            treeMap.put(4, 4);
            treeMap.put(4, 4);
            treeMap.put(5, 5);
            treeMap.put(6, 6);
            treeMap.put(6, 6);
            treeMap.put(7, 7);

            SortedMap subMap = treeMap.subMap(4, 10);// note* both 4 and 10 included
            System.out.println("SubMap " + subMap);// returns 4=4 5=5 6=6 >> key=value


            // syncorized updating like when updating array returned by list list is updated and vice versa

            //subMap.put(20, 20);// 20 out range 4-7 throws java.lang.IllegalArgumentException at runtime
            subMap.put(9, 20);
            subTree.add(9);
            System.out.println("After Updatings SubMap/Set");
            // now print the treeMap and the treeSet
            System.out.println("TreeSet " + treeSet);
            System.out.println("SubTree  " + subTree);// 4 5 6 7 9 set removes duplications 
            System.out.println("TreeMap " + treeMap);
            System.out.println("SubMap " + subMap);// returns 4=4 5=5 6=6 7=7 9=20

            // Other functions 

            System.out.println("headSet   " + treeSet.headSet(5));// set before 5 [1-5[ note* 5 not included
            System.out.println("tailSet   " + treeSet.tailSet(5));// set after [5-end] end included


        } catch (IllegalArgumentException e) {

            System.out.println("TreeMap " + treeMap);// 20 won't be added
        }

    }

    public static void inclusiveOrExclusive() {

        NavigableSet<Integer> headSetInclusive = treeSet.headSet(5, true); //[1-5] note 5 is included 

        System.out.println("******* Exculsive");
        NavigableSet<Integer> headSetExclusive = treeSet.headSet(5, false); //[1-4] and you can remove the boolean it this is the default

        SortedSet<Integer> headSetInclusiveStartExclusiveEnd = treeSet.subSet(5, 10);//[5-10[ 5-9 10 is out 
        SortedSet<Integer> cutomizedInclusiveAndExclusive = treeSet.subSet(5, true, 10, true);// same as pervious except now I can include 10 as well
    }

    public static void pollFirst() {
        NavigableSet<Integer> head1To5 = treeSet.headSet(5, true); //[1-5] note 5 is included 
        head1To5.pollFirst();
        System.out.println("HeadToFive   "+head1To5);
        System.out.println("Tree   "+treeSet); // frist elment polled 

    }
}
