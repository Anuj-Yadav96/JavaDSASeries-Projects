package LINKEDLIST;

public class CircularLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;

        }
    }

    private Node head;
    private Node tail;
    private int size;

    public CircularLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        // case 1: Empty Linked List

        if (head == null) {
            head = newNode;
            tail = newNode;
            tail.next = head; // circular collection
        }

        // non empty ll
        else {

            newNode.next = head;
            head = newNode;
            // maintain circular connection
            tail.next = head;

        }
        size++;

    }

    public void insertAtTail(int data) {
        Node newnode = new Node(data);
        // if ll is empty
        if (head == null) {
            head = newnode;
            tail = newnode;

            tail.next = head;
        } else {
            tail.next = newnode;
            tail = newnode;

            tail.next = head;
        }
        size++;
    }

    // insert using 1 indexed based
    public void insertAtPosition(int position, int data) {
        // valid positions
        // 1 to size+1
        if (position < 1 || position > size + 1) {
            System.out.println("Invalid position ");
            return;
        }
        // insert at head
        if (position == 1) {
            insertAtHead(data);
            return;
        }
        // insert at tail

        if (position == size + 1) {
            insertAtTail(data);
            return;
        }

        Node newnode = new Node(data);

        // Reach node before insertion position

        Node prevNode = head;

        // FIXED
        for (int i = 1; i <= position - 2; i++) {
            prevNode = prevNode.next;
        }

        Node currNode = newnode; // ye banane ki jaruraty nhi thi newnode bhee likhkr kar skte the
        Node nextNode = prevNode.next;


        prevNode.next = currNode;
        currNode.next = nextNode;

        size++;


    }

    public void printList() {
        if (head == null) {
            System.out.println("circular linkedlist is empty ");
            return;
        }

        Node current = head;
        // kyunki isme head pr do baar ja rhe hai isliye while loop se direct print karne me dikkat hogi
        // agar hum chahte hai ki head ek baar hi chale to do whule loop lagana padeaga

        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(Back to Head )");
    }

    public boolean search(int target) {
        // empty ll
        if (head == null) {
            System.out.println(" linked list is already empty ");
            return false;
        }

        Node current = head;

        do {
            if (current.data == target) {
                return true;
            } else {
                current = current.next;
            }
        } while (current != head);

        return false;
    }

    public void deleteHead() {
        //case 1: lll is empty
        if (head == null) {
            System.out.println("can't deleted ");
            return;
        }
        // case 2 ll has only one node

        if (head == tail) {
            head = null;
            tail = null;
            size = 0;
            return;
        }

        Node temp = head;
        head = head.next;

        // make circular connection
        tail.next = head;

        // disconnect delete node
        temp.next = null;

        size--;


    }

    public void deleteTail() {

        if (head == null) {
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            size = 0;
            return;
        }

        Node prevNode = head;

        while (prevNode.next != tail) {
            prevNode = prevNode.next;
        }

        Node temp = tail;

        tail = prevNode;
        tail.next = head;

        temp.next = null;

        size--;

    }

    public void deleteAtPosition(int position) {
        //case 1: given position is valid or not

        // FIXED
        if (position < 1 || position > size) {
            return;
        }

        // case 2 : position is equal to one
        if (position == 1) {
            deleteHead();
            return;
        }

        // case 3: position is equal to size
        if (position == size) {
            // mera confusion
            // Delete → existing node chahiye → last position = size
            // Insert → new position bana sakte ho → last insertion position = size + 1
            deleteTail();
            return;
        }

        // in between position
        Node prevNode = head;

        for (int i = 1; i <= position - 2; i++) {
            prevNode = prevNode.next;
        }

        Node currnode = prevNode.next;

        Node nextnode = prevNode.next.next;

        prevNode.next = nextnode;

        // disconnect delete node
        currnode.next = null;

        size--;

    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getHead() {
        if (head == null) {
            throw new IllegalStateException("Circular linked list is empty ");
        }
        return head.data;
    }

    public int getTail() {
        if (tail == null) {
            throw new IllegalStateException("Circular linked list is empty");
        }
        return tail.data;
    }


    public static void main(String[] args) {

        CircularLinkedList list = new CircularLinkedList();

        // ===========================
        // INSERTION
        // ===========================
        list.insertAtHead(20);
        // 20->
        list.insertAtHead(10);
        // 10->20->
        list.insertAtTail(40);
        // 10->20->40

        list.insertAtPosition(3, 30);
        // 10->20->30->40->

        // 10->20->30->40->Head
        list.printList();


        // ==========================
        // SEARCHING
        // ==========================

        System.out.println("Search 30: " + list.search(30));
        System.out.println("Search 100: " + list.search(100));


        // ================================
        // DELETION
        // ================================

        list.deleteHead();
        list.printList();

        list.deleteTail();
        list.printList();

        list.deleteAtPosition(2);
        list.printList();


        // =============================
        // UTILITY
        // =============================

        System.out.println("size : "+list.getSize());
        System.out.println("IsEmpty: "+list.isEmpty());

        // add elememtys agaim

        list.insertAtTail(100);
        list.insertAtTail(200);
        list.insertAtTail(300);

        list.printList();
        System.out.println("Head: "+list.getHead());

        System.out.println("Tail: "+list.getTail());

        System.out.println("Final Size: "+list.getSize());

        System.out.println("IsEmpty :"+list.isEmpty());
        list.printList();


    }


}

// <---  anuj yadav ,bhuipara paranipur, meja prayagraj  --->