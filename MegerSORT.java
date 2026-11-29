import java.util.Arrays;

public class MegerSORT {

    static  void Merge(int[] arr, int s , int e , int mid){
        int leftArelen=mid-s+1;
        int rightArrlen=e-mid;
        int[] leftArr=new int[leftArelen];
        int[] rightArr=new int[rightArrlen];
        // copy the left half content of arr  into leftArr
        int k=s;
        for(int i=0;i<leftArelen;i++){
            leftArr[i]=arr[k];
            k++;
        }
        // copy the right half content of arr  into rightArr
        k=mid+1;
        for(int j=0;j<rightArrlen;j++){
            rightArr[j]=arr[k];
            k++;
        }

        // merge ka exact logic
        int i=0;// left
        int j=0;// right
        k=s; // original
        while (i<leftArelen && j<rightArrlen){
            if(leftArr[i]<rightArr[j]){
                arr[k]=leftArr[i];
                i++;
                k++;
            }
            else {
                arr[k]=rightArr[j];
                j++;
                k++;
            }
        }

        // left arra is fully consume and right is not tehn copy rem elements of right array into teh ans array
        while (j<rightArrlen){
            arr[k]=rightArr[j];
            j++;
            k++;
        }
        // if rigth array is fully consumed and and left aray is not then copy rem elem of right arra into ans araray
        while (i<leftArelen){
            arr[k]=leftArr[i];
            i++;
            k++;
        }



    }
    static void MergeSort(int[] arr, int s , int e){
        if(s>=e){
            // ivalid // single ele
            return;
        }

        // break into two halves
        int mid=(s+e)/2;
       // sort the left array
        MergeSort(arr,s,mid);
        // sort the right array
        MergeSort(arr,mid+1,e);
        // megrge the both aaray
        Merge(arr,s,e,mid);


    }

    static void main() {
        int[] arr={1,3,4,2,1,5,7,2};
        int s=0;
        int e=arr.length-1;
       MergeSort(arr,s,e);
        System.out.println(Arrays.toString(arr));

    }
}
