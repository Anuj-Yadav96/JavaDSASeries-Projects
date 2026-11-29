package LINKEDLIST;

public class CircularDoublyLinkedList {
    static class Node{
        int data;
        Node previous;
        Node next;

        Node(int data){
            this.data=data;
            this.previous=null;
            this.next=null;
        }

    }


    // data members
    private Node head;
    private Node tail;
    private int size;

    // constructors
    public CircularDoublyLinkedList(){
        head=null;
        tail=null;
        size=0;
    }

    public void insertAtHead(int data){
        Node newNode=new Node(data);
        // case1: Empty LinkedList
        if (head==null) {
            head = newNode;
            tail = newNode;

            //circular connection
            head.previous=tail;
            tail.next=head;
        }

        // case2: non empty linkedlist
        else{
            newNode.next=head;
            newNode.previous=tail;

            head.previous=newNode;
            tail.next=newNode;

            head=newNode;
        }

        size++;
    }

    public void insertAtTail(int data){
        Node newNode=new Node(data);

        // case 1: if ll is empty
        if (head==null){
            head=newNode;
            tail=newNode;

            // circular connection
            head.previous=tail;
            tail.next=head;

        }

        // case2 : if ll is non-empty
        else{
            newNode.previous=tail;
            newNode.next=head;

            tail.next=newNode;
            head.previous=newNode;

            tail=newNode;
        }
        size++;

    }

    public void insertAtPosition(int position,int data){


         // given position is valid or not .
        if (position<1 || position>size+1){
            System.out.println("insertion can not be possible !");
            return;
        }
        if (position==1){
            insertAtHead(data);
            return;
        }

        if (position==size+1){
            insertAtTail(data);
            return;
        }
        Node prevNode=head;
        for (int i=1;i<=position-2;i++){
            prevNode=prevNode.next;

        }

        Node currNode=new Node(data);
        Node nextNode=prevNode.next;

        prevNode.next=currNode;
        currNode.previous=prevNode;
        nextNode.previous=currNode;
        currNode.next=nextNode;

        size++;


        
    }

    // Traversal
    public void printForward(){
        if (head==null){
            System.out.println("circular doubly ll is empty ");
            return;
        }
        Node current=head;

        do {
            System.out.print(current.data);
            current=current.next;
            if (current !=head){
                System.out.print(" <-> ");
            }

        }while (current!=head);
        System.out.println("<->(Back to Head)");
    }

    // TAil to Head
    public void printBackward(){
        if (tail==null){
            System.out.println("doubly ll is empty ");
            return;
        }
        Node current=tail;

        do {
            System.out.print(current.data);
            current=current.previous;

            if (current !=tail){
                System.out.print(" <-> ");
            }
        }while (current!=tail);
        System.out.println("<->(Back to Tail)");

    }

    // Searching traversal wala hi hai
    public boolean search(int target){
        if (head==null){
            return false;
        }
        Node current=head;

        do {
            if (current.data==target){
                return true;
            }
            current=current.next;
        }while (current!=head);
        return false;
    }

    public int getSize(){
        return size;
    }

    public boolean isEmpty(){
        return head==null;
    }

    public int getHead(){
        if (head==null){
            throw new IllegalStateException("" +
                    "Circular Doubly Linked List is empty");
        }

        return head.data;
    }

    public int getTail(){
        if (tail==null){
            throw new IllegalStateException(
                    "Circular Doubly Linked List is empty");
        }

        return tail.data;
    }
    public void deleteHead(){
        // case1 : ll is already empty
        if (head==null){
            System.out.println("Head is not available");
            return;
        }
        // case 2: ll has only one node
        if (head==tail){
            head=null;
            tail=null;
            size=0;
            return;

        }
        // case 3: if ll has greater than 1 node

        Node temp=head;
        // move head forward
        head=head.next;

        // disconnect delete node
        temp.next=null;
        temp.previous=null;


        //maintain circular connections
        head.previous=tail;
        tail.next=head;


        size--;

    }

    public void deleteTail(){
        // case 1:Empty likedList
        if (tail==null){
            System.out.println("circular doubly ll is empty :");
            return;
        }
        //case 2: only one node
        if (tail==head){
            head=null;
            tail=null;
            size=0;
            return;
        }

        // case 3: more than one node present
        Node prevNode=tail.previous;

        // tail Node  ko disconnect
        tail.next=null;
        tail.previous=null;

        // update tail
        tail=prevNode;

        // connections sahi kro new tail ke
        tail.next=head;
        head.previous=tail;

        size--;


    }
    public void DeleteAtPosition(int position){
        // valid positions: 1 to size
        if (position<1 || position>size){
            System.out.println("Invalid Position!");
            return;
        }
        //delete head
        if (position==1){
            deleteHead();
            return;
        }
        // delete tail
        if (position==size){
            deleteTail();
            return;
        }

        // in between deletion

        // Reach node before the node to be deleted
        Node prevNode=head;
        for (int i=1;i<=position-2;i++){
            prevNode=prevNode.next;
        }

        Node currNode=prevNode.next;
        Node nextNode=currNode.next;

        // remove connection
        currNode.next=null;
        currNode.previous=null;

        // add connection
        prevNode.next=nextNode;
        nextNode.previous=prevNode;

        size--;
    }


    static void main() {

        CircularDoublyLinkedList list=new CircularDoublyLinkedList();

        list.insertAtHead(20);
        list.insertAtHead(10);
        list.insertAtTail(40);

        list.insertAtPosition(3,30);

        list.printForward();
        list.printBackward();

        System.out.println("search 30: "+list.search(30));

        System.out.println("search 100: "+list.search(100));

        list.printForward();

        list.printForward();

        list.deleteHead();
        list.printForward();

        list.deleteTail();

        list.printForward();

        list.DeleteAtPosition(2);

        System.out.println("size: "+list.getSize());

        System.out.println("Is empty: "+list.isEmpty());


        // add elements again
        list.insertAtTail(100);
        list.insertAtTail(200);
        list.insertAtTail(300);

        list.printForward();
        list.printBackward();

        System.out.println("Head:"+list.getHead());
        System.out.println("Tail:"+list.getTail());
        System.out.println("Final Size:"+list.getSize());

        System.out.println("empty :"+list.isEmpty());

        list.printForward();




    }
    




}
