package LINKEDLIST;

public class SinglyLinkedList {

    static class Node {
        int data;
        Node next;

        // constructor
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // starting node
    private Node tail; // ending node
    private int size; // linked list ki size ko darshane ke liye kitne number of nodes present hai usme.

    // constructor
    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(int data) {
        Node newnode = new Node(data);

        // if ll is empty--> head and tail ko new node par point kar do
        if (head == null && tail == null) { /// iska matlab ll is empty
            head = newnode;
            tail = newnode;
        } else {
            newnode.next = head;
            head = newnode;
        }

        // increase the size by 1
        size++;
    }

    public void insertAtTail(int data) {
        Node newNode = new Node(data);

        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    /// position is 1 based indexing
    public void insertAtPosition(int position, int data) {

        if (position < 1 || position > size + 1) {
            // insertion not possible
            System.out.println(" Insertion is not possible at this position");
            return;
        }

        if (position == 1) {
            insertAtHead(data);
            return;
        }

        if (position == size + 1) {
            insertAtTail(data);
            return;
        }

        // middle me kahi par insert karna chahte hai
        Node prevNode = head;  // prevnode pointer liya ye suru me head par tha

        // move prevNode by (position-2) steps, to reach the previous node of the destination location
        for (int i = 1; i <= position - 2; i++) {
            prevNode = prevNode.next;
        }

        Node newnode = new Node(data);

        // update links
        newnode.next = prevNode.next;
        prevNode.next = newnode;

        // increment size
        size++;
    }

    // linkedList traversal
    public void printList() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println();
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getHead() {
        if (head == null) {
            return -1;
        } else {
            return head.data;
        }
    }

    public int getTail() {
        if (tail == null) {
            return -1;
        } else {
            return tail.data;
        }
    }

    public void clear() {
        // homework
        head = null;
        tail = null;
        size = 0;
    }


    // search -> returns true if target exists
    public boolean search(int target){
        Node temp=head;

        while (temp!=null){
            if(temp.data==target){
                return true;
            }
            else {
                temp=temp.next;
            }

        }
        // agar mai yaha pahuch hun iska matlab
        // linkedlist poori traverse ho chuki hai aur
        // kahi par bhee target nhi mila
        return false;

    }


    // returns 1 based position
    public int findPosition(int target){
        Node temp=head;
        int position=1;
        while (temp !=null){
            if (temp.data==target){
                return position;
            }
            else{
                temp=temp.next;
                position++;
            }
        }
        // iska matlab hum yaha tak aa gye aur poori ll taraverse bhee ho gyi aur
        // target mili bhee nhi
        return -1;
    }

    // update using position
    public void updateAtPosition(int pos , int newValue ){
        Node temp=head;

        if (pos<1 || pos>size+1){
            System.out.println(" invalid postion given at input :");
            return;
        }

        // take temp to the position given in  input
        for(int i=1;i<=pos-1;i++){
            temp=temp.next;
        }

        // ab mera temp exact postion par hai
        // replace old adata with new
        temp.data=newValue;

    }

    // update first occurence of value
    public boolean updateValue(int oldValue ,int newValue){
        Node temp=head;
        while (temp !=null){
            if(temp.data==oldValue){
                temp.data=newValue;

                return true; // agar sabko karna hota to ye nhi hota
            }
            // move to next node
            temp=temp.next;
        }
        /// agar mai yaah pahuch gya iska matalab mujhe ll me oldvalue kahi v nhi mili
        return false;

    }

    public void DeleteHead(){
        if (head==null){
            System.out.println("LInkdelist is empty cannot delete anything ");
        }
        // main logic
        head=head.next;
        size--;

        // be cautious--> check weather after deletion ll is become
        // empty or not
        if(head==null){
            tail=null;
        }

    }

    public void DeleteTail(){
        if(head==null){
            return;
        }
        // check for single node
        if(head==tail){
            head=null;
            tail=null;
            size=0;
            return;
        }
        /// for normal >1 length wali ll
        Node temp=head;
        for(int i=1;i<=size-2;i++){
            temp=temp.next;
        }
        // now temp is pointing at 2nd last node of ll
        temp.next=null;
        tail=temp;

        // size update
        size--;
    }
    public void DeleteAtPosition(int position){
        if(position<1 || position> size){
            System.out.println(" invalid position, can not delete node");

        }
        if(position==1){
            DeleteHead();
            return;
        }
        if (position==size){
            DeleteTail();
            return;
        }
        // variable setup --> prev ,curr , forward
        Node prev=head;
        // agar mai prev ko (position-2) steps move krunga toh mai
        //NodeToDelete ke piche wali node par pahuch jaunga
        for(int i=1;i<=position-2;i++){
            prev=prev.next;
        }
        Node curr=prev.next;
        Node forward=curr.next;

        // ab mai l logic
        prev.next=forward;
        curr.next=null;

        // size update
        size--;
    }

    // delete first occurence of  value
    public boolean deleteValue(int target){
        if (head==null){
            System.out.println(" deleteion not possible no  need to delete ");
            return false;
        }
        if(head.data==target){
            DeleteHead();
            return true;
        }


        Node prev=head;
        Node curr=prev.next;
        while (curr !=null){
            if (curr.data==target){
                // deletion ka logic lagao
                Node forward=curr.next;

                prev.next=forward;
                curr.next=null;

                if (tail==curr){
                    tail=prev;
                }
                size--;
                return true;
            }
            else {
                curr=curr.next;
                prev=prev.next;
            }
        }

        return false;

    }


    public static void main(String[] args) {

        SinglyLinkedList mylist = new SinglyLinkedList();

        if (mylist.isEmpty()) {
            System.out.println(" List is Empty");
        }
        System.out.println(" size of LinkedList "+mylist.getSize());

        mylist.insertAtHead(10);
        mylist.printList();

        mylist.insertAtHead(20);
        mylist.printList();

        mylist.insertAtHead(30);
        mylist.printList();

        mylist.insertAtTail(100);
        mylist.printList();

        mylist.insertAtTail(110);
        mylist.printList();

        mylist.insertAtTail(120);
        mylist.printList();

        mylist.insertAtPosition(1,22);
        mylist.printList();

        mylist.insertAtPosition(8,200);
        mylist.printList();

        mylist.insertAtPosition(5,500);
        mylist.printList();

        System.out.println("Head Data:"+mylist.getHead());
        System.out.println("Tail Data: "+mylist.getTail());

        System.out.println("Found or Not : "+mylist.search(200));
        System.out.println("Found or Not : "+mylist.search(2000));

        System.out.println("found at index : "+mylist.findPosition(30));
        System.out.println("found at index : "+mylist.findPosition(80));

        mylist.updateAtPosition(9,200);  // postion 9 par pahle 200 tha uski  ki jagah 1 aa jayega
        mylist.updateAtPosition(200,1); // postion 200 to hai hi nhi mere linkdedlist me isliye kcuh nhi update karega
        mylist.printList();


        System.out.println("updated or not : "+mylist.updateValue(500,5));
        mylist.printList();


        mylist.DeleteHead();
        mylist.printList();
        mylist.DeleteHead();
//        mylist.printList();
//        mylist.DeleteHead();
//        mylist.printList();
//        mylist.DeleteHead();
//        mylist.printList();
//
//
//        mylist.DeleteTail();
//        System.out.println("size of my ll :"+mylist.getSize());
//        mylist.printList();
//
//        mylist.DeleteAtPosition(3);
//        mylist.printList();
//        mylist.DeleteAtPosition(1);
//        mylist.printList();
//        mylist.DeleteAtPosition(2);
//        mylist.printList();



        mylist.deleteValue(120);
        mylist.printList();
        

    }
}