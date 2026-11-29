package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    static void solve(int[] nums,int l,int r, int target,List<List<Integer>> ans){
        // two sum two pointer technique
        // yaha index=joki l hai hai index+1 se surru hoga r se end hoga joki n-1 hai
        // ab hame target pta hai bs two pointer se twosum nikalan hai ho gya bs

        while (l<r) {


            if (nums[l] + nums[r] < target) {
                l++;
            } else if (nums[l] + nums[r] > target) {
                r--;
            } else {
                // matalab hamara target achieve ho gya ab n1 n2 n3 niklal kar store karna hai bs ans me
                // but but ye dekh lo kahi agla element to same nhi hai uske liye fir dekho

                while(l < r && nums[l] == nums[l + 1]) {
                    l++;
                }
                while(l < r && nums[r] == nums[r - 1]) {
                    r--;
                }
                // now store the ans
                ans.add(Arrays.asList(-target, nums[l], nums[r]));
                // qki ab ans mil gya hai to dusra triplets ke liye
                //humko dono ke aage l ko aur m ko ko pichhe karn ahi hai

                l++;
                r--;
            }
        }



    }

    static List<List<Integer>> threeSum(int[] nums){
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
        if (n<3){
            return ans;
        }
        int index=0;
        // ek ek ko fix karna hai taki n1 mil skte aur two sum me question ban paye
        for (int i=0;i<n-2;i++ ){

            if (i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int n1=nums[i];
            int targtet=-n1;
            solve(nums,i+1,n-1,targtet,ans);

        }

        return ans;
    }
    static void main() {
        int[] nums={-1,0,1,2,-1,-4};

        System.out.println(threeSum(nums));
    }
}
