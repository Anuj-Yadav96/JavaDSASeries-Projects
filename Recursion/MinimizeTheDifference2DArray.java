package Recursion;

public class MinimizeTheDifference2DArray {
    static int solve(int sum,int target,int[][] mat,int row){
        // base case
        if (row>=mat.length){
            // mtltb invalid row index par aa gya hu
            // sum is ready
            // calculate the difference between target and sum and
            // store or return min difference
            return Math.abs(target-sum);
        }
        // ek case khud solve kro baki recurion sambhal lega
        int mini=Integer.MAX_VALUE;
        // mai row index pr khada hun isme multiple columns
        // par value padi hai , aur mai har ek column ko one by one
        // consider karunga and baar baar answers ka minimum leta rahunga
        for(int num:mat[row]){
            int ans=solve(sum+num,target,mat,row+1);
            mini=Math.min(mini,ans);
        }
        return mini;
    }
    static int MinimizeTheDifference(int[][] mat,int target){
        int row=0;
        int sum=0;
        int ans=solve(sum,target,mat,row);
        return ans;

    }
    public static void main(String[] args){
        int[][] mat={{1,2,3},{4,5,6},{7,8,9}};
        int target=13;

    }
}
