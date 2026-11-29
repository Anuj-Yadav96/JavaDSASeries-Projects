package TwoDArrays;

import java.util.ArrayList;
import java.util.List;

public class TwoDEachRowMax {

    public List<Integer> MaxEachRow(int [][]arr){
        int r=arr.length;
        int c=arr[0].length;
        List<Integer> ans=new ArrayList<>();

        for (int i=0;i<r;i++ ){
            int max=arr[0][0];
            for (int j=0;j<c;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            }
            ans.add(max);

        }
        return ans;
    }


    static void main() {
        int [][]arr={{1,2,3},{3,9,5},{4,5,6}};
        TwoDEachRowMax ans=new TwoDEachRowMax();

        List<Integer> result=ans.MaxEachRow(arr);

        System.out.println(result);


    }
}
