package LINKEDLIST;

public class DeleteNodeWithoutHead {
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // humko head ka access nhi hai tab jakr given node ko delete krna hai
    static void DeleteNode(Node node) {
        Node temp = node.next;

        if (temp != null) {
            node.val = temp.val; // corrected
            node.next = temp.next;
            temp = null;
        }
    }

    static void PrintLL(Node head) {
        while (head != null) {
            System.out.print(head.val + "  ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        Node temp = head;

        for (int i = 2; i <= 20; i++) {
            temp.next = new Node(i * 10);
            temp = temp.next;
        }

        System.out.println("before deletion ");
        PrintLL(head);

        DeleteNode(head.next.next.next); // corrected

        System.out.println("after deletion ");
        PrintLL(head);
    }
}