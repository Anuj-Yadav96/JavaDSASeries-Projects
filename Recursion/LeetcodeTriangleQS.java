package Recursion;

import java.util.ArrayList;
import java.util.List;

public class LeetcodeTriangleQS {
    static int solve(List<List<Integer>> Triangle,int rowIndex, int colIndex){

        // base case
        if(rowIndex==Triangle.size()-1){
            // jis value par khade ho usse path me add kr dena aur wapas jao.
            return Triangle.get(rowIndex).get(colIndex);
        }
        // ek case hum solve krenge baki recursion sambhal lega
        int downAns=solve(Triangle,rowIndex+1,colIndex);
        int diaAns=solve(Triangle,rowIndex+1,colIndex+1);
        int finalAns=Triangle.get(rowIndex).get(colIndex)+Math.min(downAns,diaAns);
        return finalAns;
    }


    static int minimumTotal(List<List<Integer>> Triangle){

        int rowIndex=0;
        int colIndex=0;
        int ans=solve(Triangle,rowIndex,colIndex);
        return ans;

    }
    public static void main(String[] args) {

        int[][] triangle = {
                {2},
                {3, 4},
                {6, 5, 7},
                {4, 1, 8, 3}
        };

        List<List<Integer>> a = new ArrayList<>();

        for (int i = 0; i < triangle.length; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j < triangle[i].length; j++) {
                row.add(triangle[i][j]);
            }

            a.add(row);
        }

        int ans = minimumTotal(a);
        System.out.println(ans);
    }
}
