package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class printMiddleOfStack {

    public static void printMiddleElementFromStack(Deque<Integer> st,int count,int size){
        // base case
        if (count==size/2){
            int middleElement=st.peek();
            System.out.println("middle element from stack: "+middleElement);
        }

        // 1 case mai solve karunga balki recursion

        st.pop();
        count++;
        // baki recursion
        printMiddleElementFromStack(st,count,size);

    }
    static void main() {
        Deque<Integer> st =new ArrayDeque<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        int count=0;

        int size=st.size();


        printMiddleElementFromStack(st,count,size);
    }
    // JAI SHREE RAM BHAGWAN JI 🙏🙏🙏
    // anuj yadav cse





}
