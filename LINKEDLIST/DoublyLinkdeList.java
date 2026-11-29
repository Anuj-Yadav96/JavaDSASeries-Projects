package LINKEDLIST;

public class DoublyLinkdeList {
    static class Node{
        int data;
        Node previous;
        Node next;

        Node(int data){   // constructor
            this.data=data;
            this.previous=null;
            this.next=null;

        }
    }
    // data members
    private Node head;
    private Node tail;
    private int size;

    DoublyLinkdeList(){ // constructor
        this.head=null;
        this.tail=null;
        this.size=0;

    }


    // insert at head
    public void insertAtHead(int data){
        Node newnode=new Node(data);
        if(head==null && tail==null){
            head=newnode;
            tail=newnode;
        }
        else {
            newnode.next=head;
            head.previous=newnode;
            head=newnode;
        }
        // ek node add hui hai linked list me
        size++;

    } // iski time complexity O(1) qki poori ll traverse karne ki need nhi hui

    // insert at tail
    public void insertAtTail(int data){
        Node newNode=new Node(data);

        if(head==null && tail==null){
            head=newNode;
            tail=newNode;
        }
        else{
            newNode.previous=tail;
            tail.next=newNode;
            // tail update
            tail=newNode;
        }
        // update size qki ek node add hui hai
        size++;

    }// isme bhee qki tail already given tha to hame ll traverse karne ki need nhi hui isliye iski time complexity O(1)



    // insert at position

    public void insertAtPosition(int positon , int data ){
        // pahle to invalid postion ko handle kar lete hai
        if(positon<1 || positon>size+1){
            System.out.println("Invalid Position to insert Node ");
            return;
        }
        if(positon==1){
            insertAtHead(data);
            return;
        }

        if (positon==size+1){
            insertAtTail(data);
            return;
        }
        // in between kahi par node insert karne ko bola hai
        Node temp=head;
        for (int i=1;i<=positon-2;i++){
            temp=temp.next;
        }
        // ab mera temp prevNode par a chuka hai
        Node prevNode= temp;
        Node nextNode=prevNode.next;
        Node currNode=new Node(data);

        // teeno node taiyar ab change links

        currNode.previous=prevNode;
        prevNode.next=currNode;
        currNode.next=nextNode;
        nextNode.previous=currNode;
        // ek node add hui hai to size badhao
        size++;

    }

    // forward direction me printing
    public void printList(){
        if (head==null){
            System.out.println(" nothing is to be printed !!!!");
        }
        Node temp=head;

        while (temp !=null){
            System.out.print(temp.data +"->");
            temp=temp.next;
        }
        System.out.println();
    } // O(n) time

    // back direction me printing
    public void printBackward(){
        Node temp=tail;
        while(temp !=null){
            System.out.print("<-"+temp.data);
            temp=temp.previous;
        }
        System.out.println();
    }  // O(n) time


    public boolean searchInLL(int target ){
        if(head == null){
            System.out.println("No Nodes Inside LL");
        }
        Node temp=head;
        while (temp !=null){
            if (temp.data==target){
                return true;
            }
            else {
                temp=temp.next;
            }
        }

        return false;
    }

    // update first occurence
    public void updateValue(int oldValue,int newValue ){
        Node temp=head;
        while (temp !=null){
            if (temp.data==oldValue){
                temp.data=newValue;
                return;
            }
            else {
                temp=temp.next;

            }
        }

    }
    public void DeleteHead(){
        if(head==null){
            System.out.println("no need to delete");
            return;
        }
        // single node  ho to
        if(head==tail){// agar head aur tail same node par ho single node case
            head=null;
            tail=null;
            size=0; // ye mai  bhul gya tha

            return;
        }
        // linkdedlist has more thaan 1 node
        head=head.next;
        head.previous=null;

        // size update
        size--;
    }

    public  void DeleteTail(){
        if(head==null){
            System.out.println("no need to delete");
            return;
        }
        if(head==tail){// agar head aur tail same node par ho single node case
            head=null;
            tail=null;
            size=0; // ye mai  bhul gya tha

            return;
        }
        // linkdedlist has more thaan 1 node

        Node currNode=tail;
        Node prevNode=currNode.previous;

        // link change

        prevNode.next=null;
        currNode.previous=null;
        // tail updtae
        tail=prevNode;

        size--;

    }

    public void DeleteAtPosition(int positon){

        if (positon<1 || positon>size+1){
            System.out.println("Invalid Postion ");
            return;
        }
//        if(head==null){
//            System.out.println("no need to delete");
//            return;
//        }
        if (positon==1){
            DeleteHead();
            return;

        }
        if (positon==size){
            DeleteTail();
            return;
        }

        // koi in between position se node ko delete karna hai

        // firstly reach to that positon
        Node currNode=head;
        for (int i=1;i<=positon-1;i++){
            currNode=currNode.next;
        }
        // currNode is at the right place , i.e. at the node
        // which is to be deleted
        Node prevNode=currNode.previous;
        Node nextNode=currNode.next;

        // changes the linkes
        prevNode.next=nextNode;
        nextNode.previous=prevNode;
        currNode.previous=null;
        currNode.next=null;
        size--;

        // time complexity is O(n)

    }



    public static void main(String[] args){

        DoublyLinkdeList myList=new DoublyLinkdeList();
        myList.insertAtHead(10);
        myList.printList();

        myList.insertAtHead(20);
        myList.printList();

        myList.insertAtHead(30);
        myList.printList();

        myList.insertAtTail(100);
        myList.printList();

        myList.insertAtTail(110);
        myList.printList();

        myList.insertAtTail(120);
        myList.printList();

        myList.insertAtPosition(3,5000);
        myList.printList();

        myList.printBackward();

        System.out.println("found or not : "+myList.searchInLL(5000
        ));


        myList.updateValue(5000,25);
        myList.printList();

        myList.updateValue(100,25);
        myList.printList();

        myList.DeleteHead();
        myList.printList();
        myList.DeleteHead();
        myList.printList();


        myList.DeleteTail();
        myList.printList();

//        myList.DeleteTail();
//        myList.printList();
//        myList.DeleteTail();
//        myList.printList();
//        myList.DeleteTail();
//        myList.printList();
//        myList.DeleteTail();
//        myList.printList();

        myList.DeleteAtPosition(3);
        myList.printList();



    }
}
