package LINKEDLIST;

import java.util.Scanner;

public class DeleteMNodeAfterN {
    static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
            this.next=null;
        }
    }

    static void DeleteNode(int m,int n, Node head){
        Node prev=null;
        Node curr=head;

        while (curr !=null){
            // pahle to skip/ ignore m node
            for(int i=1;i<=m && curr!=null;i++){
                prev=curr;
                curr=curr.next;
            }

            // ab curr null to nhi ho gya hai ye check kr le
            if (curr == null){
                return;
            }

            // ab humko prev ko connect krn hai jaha tak delete karna hai waha tak identify karne ke baad
            for (int i=1;i<=n && curr!=null ;i++){
                curr=curr.next;
            }
            // ab humara curr waha aakr biatha hai jaha tak bich ki saari node delte krni hai m ke baad se n tak ke bich ki
            // ab connect kr do
            prev.next=curr;


        }

    }
    static void PrintLL(Node head){
        while (head !=null){
            System.out.print(head.val+"  ");
            head=head.next;
        }
        System.out.println();

    }

    static void main() {
        //Scanner sc=new Scanner(System.in);
        Node head=new Node(10);
        Node temp=head;
        for (int i=2;i<=8;i++){
            temp.next=new Node(i*2);
            temp=temp.next;

        }

        int m=3;
        int n=2;
        System.out.println("before deletion");
        PrintLL(head);
        DeleteNode(m,n,head);
        System.out.println("After deletion ");

        PrintLL(head);



    }
}
