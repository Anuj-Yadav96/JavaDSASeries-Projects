package TwoDArrays;

import java.util.ArrayList;
import java.util.List;

public class SumOfEachRow {

    public List<Integer> rowSums(int[][] arr){
        // implementation logic
        List<Integer> result= new ArrayList<>();
        int r=arr.length;
        int c=arr[0].length;
        // traversal
        for (int i=0;i<r;i++){
            int sum=0;
            for (int j=0;j<c;j++){
                sum=sum+arr[i][j];
            }
            result.add(sum);
        }
        return result;

    }

    static void main() {
        int[][] arr={
                {1,2,3},{4,5,6},{7,8,9}
        };

        // object create
        SumOfEachRow obj=new SumOfEachRow();

        // method call + return store
        List<Integer> ans=obj.rowSums(arr);

        System.out.println(ans);



    }

}
