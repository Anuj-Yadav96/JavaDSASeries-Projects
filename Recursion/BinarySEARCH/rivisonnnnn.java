package Recursion.BinarySEARCH;

public class rivisonnnnn {
    static int solve(int[] arr,int target,int s,int e){
        // base case
        if (s>e){
            return -1;
        }
        // ek case ham baki recursion
        // processing
        int mid=s+(e-s)/2;
        if (arr[mid]==target){
            return mid;
        }
        if (arr[mid]>target){
            // go left
            e=mid-1;
        } else if (arr[mid]<target) {
            // go right.
            s=mid+1;
        }
//        else {
//            return -1;
//        }

        return solve(arr,target,s,e);
    }
    static int BinarySearch(int[] arr,int target){
        int s=0;
        int e=arr.length-1;
        int ans=solve(arr,target,s,e);
        return ans;
    }
    static void main() {
        int[] arr={10,20,30,40,50,60,70,80};
        //int target=40;
        int target=20;
        int ans=BinarySearch(arr,target);
        System.out.println(ans);
    }

}
