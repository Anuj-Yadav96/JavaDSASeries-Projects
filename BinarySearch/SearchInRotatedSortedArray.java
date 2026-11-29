package BinarySearch;

public class SearchInRotatedSortedArray {

    static int findPivotIndex(int[] arr){  // yah pivot index ke liye hai
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=-1;
        if(arr[s]<arr[e]){
            //no effective rotation.
            return -1;

        }
        // binary search wala logic
        while (s<=e){
            int mid=s+(e-s)/2;
            if (arr[mid]<=arr[n-1]){
                // iska mtlb ham l2 line hai
                // ans to l1 line par hai
                // iska matalb move to left or l1
                e=mid-1;
            }
            else {
                // mid mera l1 par hai already
                // ans strore
                ans=mid;
                // move to right
                s=mid+1;
            }
        }
        return ans;
    }

    static int binarysearch(int[]arr,int s, int e,int target ){
        int n=arr.length;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;

            } else if (target>arr[mid]) {
                s=mid+1;
                
            }
            else {
                e=mid-1;
            }
        }
        return -1;
    }
    static int Search(int[] arr,int Target){
        int n=arr.length;
        int pivotIndex=findPivotIndex(arr);

        // if pivotIndex=-1; array is already sorted
        //binary search use kro
        if (pivotIndex==-1){
            int ans=binarysearch(arr,0,n-1,Target);
            return ans;

        }
        else {
            // array is not sorted , array is rotated sorted .

            // array can be devide into l1 and l2 wla logic

            // indexes for L1 wala array ka part
            int starArray1=0;
            int endArray1=pivotIndex;
            if (Target>=arr[starArray1] &&Target<=arr[endArray1]){
                int ans=binarysearch(arr,starArray1,endArray1,Target);
                    return ans;

            }


            // indexes for L2 wala array ka part
            int startArray2=pivotIndex+1;
            int endArray2=n-1;
            if (Target>=arr[startArray2] && Target<=arr[endArray2]){
                int ans=binarysearch(arr,startArray2,endArray2,Target);
                return ans;
            }
        }
        return -1;
    }
    static void main() {
        int[] arr={4,5,6,7,8,0,1,2};
        int target=0;
        System.out.println(Search(arr,target));
    }
}
