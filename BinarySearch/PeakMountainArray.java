package BinarySearch;

public class PeakMountainArray {
    static int PeakIndex(int[] arr){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int mid=s+(e-s)/2;
        int ans=n;
        while (s<=e){
            // that means aap right part me hai
            // isliye hame left Jana Chahiye qki right me descending order hai
            // to hame badi value to right me nhi milegi ..abhi ke liye isse hi ans me store kro
            if (arr[mid]>=arr[mid+1]){
                ans=mid;
                e=mid-1;

            }
            // arr[mid]<arr[mid+1];
            // iska matlab aap left part me hai (ascending order)
            // go right for badi peak value and found index...
            else{
                s=mid+1;
            }

            mid=s+(e-s)/2;
        }
        return ans;
    }
    static void main() {
        int[] arr ={0,2,4,6,5,3,1};
        System.out.println("ans is :"+PeakIndex(arr));

    }
}
