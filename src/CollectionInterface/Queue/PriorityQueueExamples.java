package CollectionInterface.Queue;

import java.util.Collections;
import java.util.PriorityQueue;

class A {
    int a;
    int b;
    String c;

    A (int a, int b, String c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
}
public class PriorityQueueExamples {
    public static void main(String[] args) {
        PriorityQueue<String> pq = new PriorityQueue<>();

        pq.add("Geeks");
        pq.add("For");
        pq.add("Geeks");

        System.out.println("Initial PriorityQueue " + pq);

        // using the method
        pq.remove("Geeks");

        System.out.println("After Remove - " + pq);

        System.out.println("Poll Method - " + pq.poll());


        PriorityQueue<A> pq1 = new PriorityQueue<>();

        // If we make a simple PriorityQueue then it is a minHeap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(2);
        minHeap.add(6);
        minHeap.add(4);
        minHeap.add(0);
        minHeap.add(1);
        minHeap.add(3);

        System.out.println(minHeap.remove());
        System.out.println(minHeap.remove());


        System.out.println("~~~~~~~~~~~~");


        // If we make a simple PriorityQueue and pass Collections.reverseOrder then it is a maxHeap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(2);
        maxHeap.add(6);
        maxHeap.add(4);
        maxHeap.add(0);
        maxHeap.add(1);
        maxHeap.add(3);

        System.out.println(maxHeap.remove());
        System.out.println(maxHeap.remove());
    }
}
