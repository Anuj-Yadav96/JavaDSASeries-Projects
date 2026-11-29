//package Recursion;
//
//public class QuickSort {
//    static int partition(int[] arr,int low,int high) {
//        // choose pivot index -> starting element,ending element ,random element
//        int s = low;
//        int e = high;
//        int pivotElemnet = arr[s]; // ye aap kisi ko bhee ko maan sakte ho
//        // iss pivot element ko iski correct position par rakhdo   jiske multiple tarike hai O(n) teeno me lagta hai
//        // count based approach  , lomuto and haare etc
//
//        // hum yaha count based approach rakhne wale hai
//        int count = 0;
//        for (int i = s; i < e; i++) {
//            if (arr[i] <= pivotElemnet) {
//                count++;
//            }
//        }
//        int correctposition = s + count;
//        // place pivot index at its correct position
//        // swap pivot element with that is present at its correct positon
//        int temp = arr[correctposition];
//        arr[correctposition] = arr[s];
//        arr[s] = temp;
//        // ab bs left right me make sure krna hai ki chhote aur bade element respectively place kar de (pivot element se chhote bade elements ki b aat ho rhi hai )
//        int i = s;
//        int j = e;
//
//        while (i < correctposition && j > correctposition) {
//            // left part me
//        }
//
//
//    }
//
//    static void quicksort(int[] arr,int low,int high){
//        int s=low;
//        int e=high;
//        // base case
//        if(s>=e){
//            // invalid or single element to sort karne ki need nhi hai
//            return;
//
//        }
//        // partitioning
//        // ye wo index hai jo humn eek pivot element ko mana tha usko ab sahi jagah par rakh diya hai
//        int pivotindex=partition(arr,low,high); // qki isi basis pr lef right prat batayenge na
//        // left wala part recursion se sort karwana hai
//        quicksort(arr,s,pivotindex-1);
//        // right part rec se sort karwa lo
//        quicksort(arr,pivotindex+1,e);
//
//        // ek case hum solve karenege baki rec sambhal lega to hum ye
//        // ye partition wali call marke pivot element ko uske sahi jagah par pivotIndex place kar diya baki left right rec se sort
//
//    }
//    static void main() {
//
//    }
//}
