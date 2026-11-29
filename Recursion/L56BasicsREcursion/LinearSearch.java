package Recursion.L56BasicsREcursion;

public class LinearSearch {
    static void FindTarget(int[] arr,int i,int Target){
        if (i==arr.length){
            return;
        }
        if (arr[i]==Target){
            System.out.println("Value Is Found At Index :"+i);
        }
        FindTarget(arr,i+1,Target);
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,1,-1,3};
        int i=0;
        int target=3;
        FindTarget(arr,i,target);

    }
}   //Time Complexity → O(n) ,  //Space Complexity → O(n)
