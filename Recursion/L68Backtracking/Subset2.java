package Recursion.L68Backtracking;
// same type of two number input array ,me aa sakti hai par subset me duplicate allow nhi hai


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subset2 {
    static void solve(int[] nums,int index,List<Integer> output ,List<List<Integer>> ans){
        // base case
        if (index>=nums.length){
            // iska matlab output (subseq) ready hai is list me
            // is suseq ko store karna hai ans me
            ans.add(new ArrayList<>(output));
            return;//Base case par answer store karne ke baad recursion ko wahi rokna hai, isliye return.

        }
        // include exclude case
        int currValue=nums[index];
        output.add(currValue);
        solve(nums,index+1,output,ans);
        // Backtracking
        output.remove(output.size()-1);

        // assume currval=3
        // 3 3 3 4

        // duplicate se bachne wala step
        // while excluding , ignore the same element and move on the new element
        // ye exclude wala logic ek assumption par based hai array sorted hona chahiye
        while (index+1<nums.length && nums[index]==nums[index+1]){ // ye dhyan se samajho
            index++;

        }
        // exclude ka call
        solve(nums,index+1,output,ans);
    }
    static List<List<Integer>> subset(int[] nums){
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int index=0;
        solve(nums,index,output,ans);
        return ans;
    }
    static void main() {
        int[] nums={1,2,2};
        System.out.println(subset(nums));

    }
}
