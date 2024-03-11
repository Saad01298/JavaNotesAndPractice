package Coding.LoveBabbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class Array3KthSmallestLargestElementInUnsortedArray {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>(List.of(3,12,7,107,235,1,90,2,28,31,10,43,20));
        int k = 4; //kth smallest and kth largest

        // nlogk - IMPORTANT
        /*
        We use PriorityQueue class to implement Heaps in Java. By default, Min Heap is implemented by this class.
        To implement Max Heap, we use Collections.reverseOrder() method.
        */

        PriorityQueue<Integer> minHeap1 = new PriorityQueue<>();
        for (int i = 0; i < arrayList.size(); i++)
            minHeap1.add(arrayList.get(i));

        for (int i = 0; i < k-1; i++)
            minHeap1.remove();

        System.out.print("kth smallet element => "+minHeap1.remove()+"\n");


        PriorityQueue<Integer> maxHeap1 = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < arrayList.size(); i++)
            maxHeap1.add(arrayList.get(i));

        for (int i = 0; i < k-1; i++)
            maxHeap1.remove();

        System.out.print("kth largest element => "+maxHeap1.remove());
    }
}