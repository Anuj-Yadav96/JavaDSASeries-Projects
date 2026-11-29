package LINKEDLIST.L81;


public class reverseALinkedList {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }

    }

    static void main() {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head.next.next.next.next=new Node(50);

        Node temp=head;

        while(temp !=null){
            System.out.print(temp.data+" ");
            temp=temp.next;

        }

        System.out.println("\nhead is : "+head.data);


        Node curr=head;
        Node prev=null;

        while (curr !=null){ // there are two aproaches to reverse the LL 1 is iterative
            Node forword=curr.next;

            curr.next=prev;
            prev=curr;
            curr=forword;

        }

        System.out.println("new Node : "+prev.data); // time complexity O(n).

        // recursive approach is


        // base case

    }


}
