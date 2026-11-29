package Recursion.L68Backtracking;

import java.util.ArrayList;
import java.util.List;

public class subset1 {

    static void solve(int[] nus,int index,List<Integer> output,List<List<Integer>>ans){
        // base case
        if(index>=nus.length){
            // subsequence ready hai--> output wali list me
            // iss subsequence ko store karna hai ans me
            ans.add(new ArrayList<>(output));
            return;
        }

        // include exclude pattern
        int currValue=nus[index];
        // include
        output.add(currValue);
        solve(nus,index+1,output,ans);

        /// BACKTRACKING STEP
        output.remove(output.size()-1);
        // exclude case
        solve(nus,index+1,output,ans);
    }
    static List<List<Integer>> subset(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index=0;
        solve(nums, index,output,ans);
        return ans;
    }

    static void main(){
        int[] nums={1,2,3};
        System.out.println(subset(nums));

    }
}
