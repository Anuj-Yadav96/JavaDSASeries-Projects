package BinarySearch;

public class GetLowerBound {
    static int LowerBound(int arr[],int target){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=-1;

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
    static void main() {
        int arr[]={10,20,30,30,30,30,30,40,50};
        int target=50;
        int ans=LowerBound(arr,target);
        System.out.println(ans);
    }
}
