package Recursion.L56BasicsREcursion;

public class MinEle {
    static void FindMin(int[] arr,int i,int mini){
        if (i==arr.length){
            System.out.println(mini);
            return;
        }
        if (arr[i]<mini){
            mini=arr[i];
        }
        FindMin(arr,i+1,mini);

    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,1,-1,3};
        int i=0;
        int mini=Integer.MAX_VALUE;
        FindMin(arr,i,mini);

    }   //Time Complexity → O(n) ,  //Space Complexity → O(n)
}
