package javacollectionFramwork;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueBasics {
    static void main() {
        Queue<Integer>  pq =new PriorityQueue<>((a,b)->b-a);

        // default behaviour ---> priorityqueue ki ye hai ki -->Integer ==> less value --> High priority (minHeap)

        //maxHeap= in case of Integers --> high value --> highPriority. uske liye== Queue<Integer>  pq =new PriorityQueue<>((a,b)->b-a);
        // pq= Strings --> comparator


        pq.offer(40);
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.poll());



    }
}
