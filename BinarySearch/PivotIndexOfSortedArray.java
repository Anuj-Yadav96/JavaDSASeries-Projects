package BinarySearch;

public class PivotIndexOfSortedArray {


    static int FindPivotIndex(int[] arr){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int mid=s+(e-s)/2;
        int ans=n;

        while (s<=e){
            if(arr[mid]<arr[n-1]){
                // go right
                e=mid-1;
            }
            else {
                ans=mid;
                // go right
                s=mid+1;
                mid=s+(e-s)/2;


            }

            return ans;


        }


        return -1;
    }

    static void main() {
        int[] arr={50,60,70,10,20,30,40};
        int ans=FindPivotIndex(arr);
        System.out.println("The pivot index is :"+ans);

    }
}
