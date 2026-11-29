package Recursion.BinarySEARCH;

public class BinarySearchBasic {
    static int solve(int[] arr,int target,int s,int e){
        // base case
        if (s>e){
            return -1;
        }
        // EK case solve krte hai appan
        // processing or binary search ka logic
        int mid=s+(e-s)/2;
        if (arr[mid]==target){
            return mid;
        }
        if (arr[mid]>target){
            // move to left
            e=mid-1;
        } else if (arr[mid]<target) {
            // go right
            s=mid+1;
        }
        // Recursive call maar dete hai
       return  solve(arr,target,s,e);

    }
    static int binarySearch(int[] arr,int target){
        int s=0;
        int e=arr.length-1;

        int ans=solve(arr,target,s,e);
        return ans;
    }

    public static void main(String[] args) {
        int arr[]={-1,0,3,5,9,12};
        int target=9;
        int result=binarySearch(arr,target);
        System.out.println(result);

    }
}
