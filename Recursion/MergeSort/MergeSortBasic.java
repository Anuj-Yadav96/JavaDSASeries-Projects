package Recursion.MergeSort;

import java.util.Arrays;

public class MergeSortBasic {
    static  void merge(int [] arr,int s, int e, int mid){
        int leftArrLen=mid-s+1;
        int rightArrLen=e-mid;

        int[] leftArr=new int[leftArrLen];
        int[] rightArr=new int[rightArrLen];
        // copy the left half content of arr into leftArr
        int k=s;
        for(int i=0;i<leftArrLen;i++){
            leftArr[i]=arr[k];
            k++;
        }
        // copy the right half content of arr into rightArr
        k=mid+1;
        for(int j=0;j<rightArrLen;j++){
            rightArr[j]=arr[k];
            k++;
        }


        // merge ka exact logic
        int i=0; // left wala arr
        int j=0; // right wala arr
        k=s; // origial arr
        while(i<leftArrLen && j<rightArrLen){
            if(leftArr[i]<rightArr[j]){
                arr[k]=leftArr[i];
                i++;
                k++;
            }
            else{
                arr[k]=rightArr[j];
                j++;
                k++;
            }
        }
        // if left arary is fully consumed and right is not
        // then copy eelments of right array into the ans arraay
        while (j<rightArrLen){
            arr[k]=rightArr[j];
            j++;
            k++;

        }
        // is right array is fulluy consumed and leftis not
        // then copy the remaining elements of left arraay into the ans array
        while (i<leftArrLen){
            arr[k]=leftArr[i];
            i++;
            k++;
        }

    }
    static void mergeSort(int[] arr, int l, int r){
        int s=l;
        int e=r;
        if(s>=e){ // s>e  mtltb invalid arr waaps jao && s==e mtlab single element to wo to already sorted hai
            return;
        }

        // break into 2 halves
        int mid=(s+e)/2;
        // lets sort the left array
        mergeSort(arr,s,mid);
        // lets sort the right array
        mergeSort(arr,mid+1,e);
        // merge both the half
        merge(arr,s,e,mid);

    }
    static void main() {
        int[] arr = {8, 3, 5, 4, 7, 6, 1, 2};
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    // Question --> how to write the code for in-place merge sort

    // time and space complexity
}
