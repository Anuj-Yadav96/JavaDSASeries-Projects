package LINKEDLIST.L82;

public class midOfNode {
    // tarika 1st::::::::::::::: O(n)+O(n/2).
    static class Node{
        int val;
        Node next;

        Node(int val){
            this.val=val;
            this.next=next;
        }

    }

    static void main() {
        Node list=new Node(1);
        list.next=new Node(2);
        list.next.next=new Node(3);
        list.next.next.next=new Node(4);
        list.next.next.next.next=new Node(5);
        list.next.next.next.next.next=new Node(6);

        Node temp=list;
        int size=0;
        while(temp !=null){
            temp=temp.next;
            size++;

        }
        temp=list;

        for(int i=1;i<=size/2;i++){
            temp=temp.next;
        }

        System.out.println("Middle Value Of Node Is: "+temp.val);


        // METHOD 2::::::::::       slow fast approach


        Node slow=list;   // yha list head se suru hai mtlb list.val hi head ki value hai
        Node fast=list;


        while(fast !=null){
            fast=fast.next;
            if(fast !=null){
                fast=fast.next;
                slow=slow.next;
            }
        }
        System.out.println("mid is by single pass method O(n/2): "+slow.val);

    }



}
