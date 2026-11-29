package BinarySearch;

public class NumberOfOccurence {
    static int Lowerbound(int arr[],int target){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=n;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]>=target){
                ans=mid; // Lower Bound
                e=mid-1; // left move
            }
            else {
                s=mid+1;
            }

        }
        return ans;

    }
    static int UpperBound(int []arr,int target){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=n;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]<=target){
                // move right
                s=mid+1;
            }
            else {// arr[mid]>target.
                // store ans
                ans=mid;
                // go left
                e=mid-1;
            }
        }
        return ans;
    }
    static void main() {
        int arr[]={10,20,30,30,30,30,30,40,50};
        int target=50;
        int ans=UpperBound(arr,target)-Lowerbound(arr,target);
        System.out.println(ans);
    }
}



