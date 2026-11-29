package TwoDArrays;

import java.util.ArrayList;
import java.util.List;

// har row ka minimum element store kro in a list
public class TwoDEachRowMin {
    public List<Integer> rowMin(int [][]arr){
        int n=arr.length;
        int m=arr[0].length;
        List<Integer> result=new ArrayList<>();
        for (int i=0;i<n;i++){
            int min=arr[0][0];
            for (int j=0;j<m;j++){
                if(arr[i][j]<min){
                    min=arr[i][j];
                }
            }
            result.add(min);
        }
        return result;
    }

    static void main() {
        int arr[][]={{1,2,3},{2,3,4},{0,2,-2}};
        // object creation

        TwoDEachRowMax object=new TwoDEachRowMax();


    }

}
