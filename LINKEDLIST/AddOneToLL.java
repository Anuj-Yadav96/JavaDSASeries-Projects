package LINKEDLIST;

public class AddOneToLL {
    public static class Node{
        int val;
        Node next;

        Node(int val){
            this.val=val;
            this.next=null;

        }

    }


    static Node revers(Node head){
        Node prev=null;
        Node curr=head;

        while(curr !=null){
            Node forword=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forword;
        }
        return prev;
    }


    static void main() {
        Node head= new Node(9);
        head.next= new Node(9);
        head.next.next= new Node(8);


        // step 1 reverse original ll
        head=revers(head);

        // step 2 add 1 ka main logic
        Node curr=head;
        int carry=1;
        while (curr !=null){
            int NodeVal= curr.val;
            int sum=NodeVal +carry;
            int digit=sum %10;
            // insert this digit into curr node
            curr.val=digit;

            // age pass karne ke liey koi carry to nhi hai
            carry=sum/10;


            // agar last me carry bach ajta hai to uske liey ek node badhana ahi carry ko addd krne ke liey
            if(curr.next ==null && carry>0){
                curr.next=new Node(carry);
                carry=0; // qki carry use ho chuka hai isliye carry ko zero kar  dia
            }

            // move curr ko aage
            curr=curr.next;

        }

        // reverse ll again
        head=revers(head);
        // return head of modified ll
        // return head;

        Node temp=head;
        while (temp !=null){
            System.out.print(temp.val +" ");
            temp=temp.next;

        }


    }
}
