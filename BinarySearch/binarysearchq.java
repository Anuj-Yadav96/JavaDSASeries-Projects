package BinarySearch;

public class binarysearchq {
    static int binarySearch(int arr[],int target){
        int n=arr.length;
        int start=0;
        int end=n-1;
        int mid=start+(end-start)/2;

        while (start<=end){ // possible array
            // compare target with mid-value
            if (arr[mid]==target){
                return mid; // target found
            //
            } else if (target>arr[mid]) {// go to right
                start=mid+1;

            }
            else { // go to left in increasing array
                end=mid-1;
            }
            // update mid
            mid=start+(end-start)/2;
        }
        // agaar ham loop se bahar aaa gye hai iska hai matalab hai ki
        // number not found
        return -1;
    }

    static void main() {
        int arr[]={10,20,30,31,32,33,34,35};
        int target=33;
        int ans=binarySearch(arr,target);
        System.out.println(ans);


    }
}
