package Recursion.L56BasicsREcursion;

public class PrintArray {
    static void printArray(int[] arr,int count){
        // base case
        if (count==arr.length){ // OR count>=arr.length
            return;
        }
        System.out.println(arr[count]);
        printArray(arr,count+1);

    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int count=0;
        printArray(arr,count);

    }
}   // TIME COMPLEXITY -->  O(n)    ,SPACE COMPLEXITY--> O(n)
