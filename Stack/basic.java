package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class basic {

    static class MyStack{
        // private data members

        private int[] arr;
        private int capacity;
        private int top;
        // constructor
        public MyStack(int capacity){
            this.capacity=capacity;
            arr=new int[capacity];
            this.top=-1;

        }

        // member functions

        public void push(int value){

            if (top==capacity-1){
                System.out.println("can't insert elements stack over flow ");
                return;
            }
            else{
                top++;
                arr[top]=value;
            }

        }// Time Complexity:O(1)

        public void pop(){
            if (top==-1){
                System.out.println("not pop / delete elemets stack under flow ");
                return;
            }
            else{
                arr[top]=-1;
                top--;
            }

        }// Time Complexity:O(1)

        public int peek(){
            if (top==-1){
                System.out.println("stack is empty");
                return -1;

            }
            //else
            return arr[top];


        } // Time Complexity:O(1)

        public int getSize(){
            // size= current number of elements in stack
            return top+1;

        } // Time Complexity:O(1)

        public int getCapacity(){
            return this.capacity;

        } // Time Complexity:O(1)

        public boolean checkEmpty(){
            if (top==-1){
                return true;
            }
            return false;

        } // Time Complexity:O(1)


    }

    public static void printStack(MyStack st){
        while (! st.checkEmpty()){
            System.out.print(st.peek()+" ,");
            
            st.pop();
        }
    }


    static void main() {

        MyStack st=new MyStack(3);
        st.push(10);
        System.out.println("stack ka size: "+st.getSize());

        st.push(20);
        System.out.println("stack ka size: "+st.getSize());

        st.push(30);
        System.out.println("stack ka size: "+st.getSize());
//        st.pop();
//        st.pop();
//        st.pop();

        System.out.println("stack ka top: "+st.peek());

        printStack(st);

//        st.push(40);
//
//        st.pop();
//        System.out.println("stack ka size: "+st.getSize());
//
//        st.pop();
//        System.out.println("stack ka size: "+st.getSize());

//        st.pop();
//        System.out.println("stack ka size: "+st.getSize());



//        System.out.println(st.checkEmpty());
//        System.out.println(st.getCapacity()); // ye ek baar  ban gya to chnage nhi hoga push pop se








//        Deque<Integer> st=new ArrayDeque<>();
//
//        st.push(10);
//        st.push(20);
//        st.push(30);
//
//        System.out.println("stack size"+st.size());
//
//        // 30 pop hua ab stack ke top par 20 nazar aa rha hoga
//        st.pop();
//        System.out.println("stack ka top element: "+st.peek());
//        System.out.println("stack size"+st.size());
//        st.pop();
//        st.pop();
//
//        System.out.println(st.isEmpty());




    }
}
