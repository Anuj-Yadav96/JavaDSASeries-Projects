package ArraysPractice;

public class part4lec30 {

    static int[] targetValue(int[] arr,int target){
        int n=arr.length;
        for (int i=0;i<=n-2;i++){
            for (int j=i+1;j<=n-1;j++){
                if(arr[i]+arr[j]==target){
                    int ans[]={i, j};
                    return ans;
                }

            }
        }
        int res[]={};  // yaha tak kabhi aayega hi nhi qki uniqe solution hai qs me bola hai
        return res;

    }

    static int findRepeatingElement(int []arr){
        int i=0;
        int j=1;
        int n=arr.length;
        while(j<n){
            if(arr[i]!=arr[j]){
               i++;
               j++;
            }
            else {
                return arr[j];
            }

        }
        return arr[j];


    }



    static void main() {
        int arr[]={1,2,3,4,6,2};
        int ans=findRepeatingElement(arr);
        System.out.println(ans);
//        int ans[]=targetValue(arr,10);
//        System.out.println(ans[0]+" "+ans[1]);


    }

}
