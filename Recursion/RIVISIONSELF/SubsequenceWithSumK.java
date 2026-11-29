package Recursion.RIVISIONSELF;

public class SubsequenceWithSumK {
    static boolean solve(int[] arr,int k,int index,int sum){
        // base case
        if(index>=arr.length){
            // iska matlab ham last tak aa chuke hai
            if (sum==k){
                return true;
            }
            else {
                return false;
            }
        }

        // ek case hum baki recursion
        int currentValue=arr[index];
        // exlcude ka ans
        boolean excludeKaAns=solve(arr,k,index+1,sum);
        // include ka ans
        boolean includeKaAns=solve(arr,k,index+1,sum+currentValue);

        boolean finalAns=excludeKaAns || includeKaAns;
        return finalAns;
    }
    static boolean IsSubSeq(int[] arr,int k){
        int index=0;
        int sum=0;
        boolean ans=solve(arr,k,index,sum);
        return ans;
    }
    static void main() {
        int[] arr = {10, 1, 2, 7, 6, 1, 5};
        int k = 8;
        System.out.println(IsSubSeq(arr,k));
    }
    }