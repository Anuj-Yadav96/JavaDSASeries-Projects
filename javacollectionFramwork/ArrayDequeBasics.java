package javacollectionFramwork;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeBasics {
    static void main() {
        Deque<Integer> q= new ArrayDeque<>();
        q.offer(10);
        q.addFirst(5);
        q.addLast(50);
        System.out.println(q);

        q.pollLast();
        System.out.println(q);
        q.pollFirst();
        System.out.println(q);
        System.out.println(q.size());
        System.out.println(q.peekFirst());
        System.out.println(q.peekLast());
        System.out.println(q.peek());
    }
}
