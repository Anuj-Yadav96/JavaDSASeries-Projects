package LINKEDLIST;

public class SortLL0s1s2s {
    static class Node {
        int val;
        Node next;

        Node(int data) {
            this.val = data;
            this.next = null;
        }
    }

    static void PrintList(Node head) {

        while (head != null) {
            System.out.print(head.val+" -> ");
            head = head.next;
        }
        System.out.println();

    }

    static Node addition() {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(2);
        head.next.next.next = new Node(1);
        head.next.next.next.next = new Node(0);
        head.next.next.next.next.next = new Node(1);
        System.out.println("Before Sorting !");
        PrintList(head);


        // teen dummy node banakar solve karenge isko
        if (head == null) {
            return head;
        }


        Node ZeroHead = new Node(-1);
        Node ZeroTail = ZeroHead;

        Node OneHead = new Node(-1);
        Node OneTail = OneHead;

        Node TwoHead = new Node(-1);
        Node TwoTail = TwoHead;

        Node temp = head;

        while (temp != null) {

            if (temp.val == 0) {
                Node NodetoInsert = temp;
                temp = temp.next;
                ZeroTail.next = NodetoInsert;
                ZeroTail = NodetoInsert;


            } else if (temp.val == 1) {
                Node NodetoInsert = temp;
                temp = temp.next;
                OneTail.next = NodetoInsert;
                OneTail = NodetoInsert;

            } else if (temp.val == 2) {

                Node NodetoInsert = temp;
                temp = temp.next;
                TwoTail.next = NodetoInsert;
                TwoTail = NodetoInsert;
            }

        }

        // now my all three sublists are ready to join
        // lets join
        ZeroTail.next = (OneHead.next != null) ? OneHead.next : TwoHead.next;

        OneTail.next = TwoHead.next;

        TwoTail.next = null;


        // manually delete zeroHead joki dummy hai baki dummy nodes deleted hai
        ZeroHead = ZeroHead.next;

        System.out.println("After Sorting !");
        PrintList(ZeroHead);
        return ZeroHead;

    }

    public static void main(String[] args) {

        addition();
    }

}