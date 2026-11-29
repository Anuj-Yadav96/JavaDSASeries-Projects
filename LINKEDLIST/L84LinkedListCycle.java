
package LINKEDLIST;

import java.util.HashMap;

public class L84LinkedListCycle {

    // Node class to create linked list nodes
    static class ListNode {
        int val;
        ListNode next;

        // Constructor to initialize node
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Function to detect cycle using HashMap
    public static boolean hasCycle(ListNode head) {

        // Step 1: Create HashMap to store visited nodes
        // Key = Node reference, Value = Boolean (visited)
        HashMap<ListNode, Boolean> map = new HashMap<>();

        // Step 2: Start traversing from head
        ListNode temp = head;

        // Step 3: Traverse until temp becomes null
        while (temp != null) {

            // Step 4: Check if current node is already visited
            if (map.containsKey(temp)) {

                // Same node visited again means cycle exists
                return true;
            }

            // Step 5: Store current node in HashMap
            // Mark this node as visited
            map.put(temp, true);

            // Step 6: Move to the next node
            temp = temp.next;
        }

        // Step 7: If temp becomes null, no cycle exists
        return false;
    }

    public static void main(String[] args) {

        // Step 1: Create four nodes
        ListNode head = new ListNode(3);
        ListNode second = new ListNode(2);
        ListNode third = new ListNode(0);
        ListNode fourth = new ListNode(-4);

        // Step 2: Connect nodes to form a linked list
        // 3 -> 2 -> 0 -> -4
        head.next = second;
        second.next = third;
        third.next = fourth;

        // Step 3: Create a cycle
        // Connect last node (-4) back to node (2)
        fourth.next = second;

        // Step 4: Call function and print result
        System.out.println(hasCycle(head));
    }
}

