package javacollectionFramwork;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class StackBasics {
    static void main() {
        Deque<Integer> stack=new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack);
        stack.pop();  // sabse upaar ka ele remove joki 30 hai
        System.out.println(stack);
        System.out.println(stack.peek()); // sabse uppar ka element 20 hai

    }
}
