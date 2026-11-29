package Recursion.L56BasicsREcursion;

public class CountEl {
    static void CountFreq(int[] arr, int i,int target,int count){
        if (i>=arr.length){
            System.out.println(count);
            return;
        }
        if (arr[i]==target){
            count++;
        }
        CountFreq(arr,i+1,target,count);

    }
    public static void main(String[] args){
            int[] arr={1,2,3,4,5,1,-1,3};
            int i=0;
            int count=0;
            int target=3;
            CountFreq(arr,i,target,count);
    }
}    //Time Complexity → O(n) ,  //Space Complexity → O(n)
