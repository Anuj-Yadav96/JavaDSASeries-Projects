package Recursion.L56BasicsREcursion;

public class MaxEle {
    static void FindMax(int[] arr,int maxi ,int i){
        if (i==arr.length){
            System.out.println(maxi);
            return;
        }
        if (arr[i]>maxi){
            maxi=arr[i];
        }
        FindMax(arr,maxi,i+1);


    }


    public static void main(String[] args){
        int[] arr={1,2,3,4,45,5,6,};
        int i=0;
        int maxi=Integer.MIN_VALUE;
        FindMax(arr,maxi,i);

    }    //Time Complexity → O(n) ,  //Space Complexity → O(n)

}
