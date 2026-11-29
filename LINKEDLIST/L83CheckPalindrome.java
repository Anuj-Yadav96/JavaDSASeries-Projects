package LINKEDLIST;

public class L83CheckPalindrome {

    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    static Node middleNode(Node head){
        Node slow=head;
        Node fast=head;
        while (fast !=null){
            fast=fast.next;
            if (fast!=null){
                fast=fast.next;
                slow=slow.next;
            }
        }
        return slow;
    }
    static Node reverseList(Node head){
        Node curr=head;
        Node prev=null;
        while (curr !=null){
            Node forward=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forward;
        }
        return prev;
    }


    static void main() {
        Node head=new Node(1);
        head.next=new Node(2);
        head.next.next=new Node(3);
        head.next.next.next=new Node(7);
        head.next.next.next.next=new Node(1);
        if(head==null){
            System.out.println(true);
        }
        if(head.next==null){ // sirf 1 node hai
            System.out.println(true);
        }


        // Mid-Point LL->Break

        Node midNode=middleNode(head);
        //List 1 ,List 2 Separate
        Node temp=head;
        while (temp.next !=midNode){
            temp=temp.next;
        }
        temp.next=null;
        // Reverse the LL2
        Node reverse=reverseList(head);
        // Compare Both LL1 and LL2

        Node temp1=head;
        Node temp2=reverse;

        while (temp1 !=null && temp2 !=null){
            if(temp1.data!=temp2.data){
                System.out.println(false);
                break;
            }else{
                temp1=temp1.next;
                temp2=temp2.next;
            }
        }

        // return true or false
        System.out.println(true);

        /// see in leetcoddddddde




    }

}
