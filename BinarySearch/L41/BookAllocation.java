package BinarySearch.L41;

public class BookAllocation {
    static boolean IsValidAns(int[] arr, int k , int MaxPages){
        // check weather mid OR MaxPages  is valid solution or not
        int Studentcount=1;
        int pages=0;
        for (int i=0;i<arr.length;i++){
            if(pages+arr[i]<=MaxPages){
                // iska matalab current book can be assigned.
                // as it is not out of limit
                // then assigned or allocated
                pages=pages+arr[i];
            }
            else {
                // current student ko current book
                // can not be Assigned wala case
                Studentcount++;
                if (Studentcount>k){
                    return false;
                }
                // dusra case ye ban sakta hai false ka ki
                // jo book assign karne ja rhe ho wo khud Maxpages(mid) se jyda ho
                // Qki maan lo 100 pages ki limit par isme to
                // 120 pages hai to ye wali book to unusigned rahegi is retrun false.
                if (arr[i]>MaxPages){
                    return false;     // uppar ke dono if isko aur usko Or ke sath likh skte ho
                }
                else {
                    // can assign to new student
                    pages=0;
                    pages=pages+arr[i];
                }
            }
        }
        // loop se bahar aap tabhi nikaloge jab
        // saari ki saari book aasigned kr di hogi
        return true;

    }
    static int FindPages(int[] arr, int k ){
        // to find the valid ans book count must be >= student present.
        if (arr.length<k){
            return -1;
        }
        int n=arr.length;
        int s=1;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        int e=sum;
        int ans=-1;
        while (s<=e){
            int mid=s+(e-s)/2;
            if(IsValidAns(arr,k,mid)){
                // true wala case
                ans=mid;
                e=mid-1;
            }
            else {
                /// false wala casee
                s=mid+1;
            }
        }
        return ans;
    }

    static void main() {
        int[] arr={12,34,67,90};
        int k=2;
        int ans=FindPages(arr,k);
        System.out.println(ans);

    }
}
