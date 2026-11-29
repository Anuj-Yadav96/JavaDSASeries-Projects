package ArraysPractice;

import java.util.Scanner;

public class practiceQs {
    // / Q1. avg of elements
    static double getAvg(int arr[]) {
        double sum = 0;
        for (int i : arr) {
            sum += i;
        }
        double avg = sum / arr.length;
        return avg;
    }

    static int[] multiply10(int arr[]) {
        int size = arr.length;
        int newArray[] = new int[size];
        for (int i = 0; i < size; i++) {
            int element = arr[i];
            int newElement = element * 10;
            newArray[i] = newElement;
        }
        // return updated ARRAYS
        return newArray;
    }

    // linear search
    static boolean targetvalue(int arr[],int target){
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                return true;
            }
        }
        // agar ek baar bhi return true nhi hua
        // iska mtlb target isme present nhi hai
        // return false
        return false;
    }
    // max element finding .....
    static int getmax(int arr[]){
        int max=arr[0];
        for (int i=1;i<arr.length;i++){
             max=Math.max(max,arr[i]);
        }
        return max;

//        for (int i=0;i<arr.length;i++){
//
//            if (arr[i]>=max){
//                max=arr[i];
//            }
//        }
//        return max;
    }

    static int[] sumOfPosNeg(int arr[]){
        int posSum=0;
        int negSum=0;
        for (int i=0;i<arr.length;i++){
            if(arr[i]<0){
                negSum+=arr[i];
            }
            else
                posSum+=arr[i];
        }
        int ans[]={negSum,posSum};
        return ans;
    }

    static int[] countZerosOnes(int arr[]){
        int countZeros=0;
        int countOnes=0;
        for (int i=0;i<arr.length;i++){
            if(arr[i]==1){
                countOnes++;
            }
            else countZeros++;
        }
        int[] ans={countZeros,countOnes};
        return ans;
    }

    static int unsortedElement(int arr[]){
        for (int i=0;i<arr.length;i++){
            if(arr[i+1]>arr[i]){
                // iska matalb koi unsorted element hi nhi hai .
            }
            else return arr[i+1];
        }
        return -1;

    }

    // Homework Questions
    static int[] swapAlterEle(int arr[]){
        int size=arr.length;
        int[] brr =new int[size];
        for (int i=0;i<size-1;i+=2){
            brr[i]=arr[i+1];
            brr[i+1]=arr[i];

            // agar size odd hai tab
            if(size%2!=0){
                brr[size-1]=arr[size-1];
            }
        }
        return brr;
    }



    static void main() {
        int arr[] = {1, 2, 3, 4, 5, 6};

//        int arr[]={1,2,3,4,5,6};
//        int [] ans=swapAlterEle(arr);
//        for (int i:ans){
//            System.out.println(i);
//        }
//        int arr[]={1,2,3,5,4,6};
//        int ans=unsortedElement(arr);
//        System.out.println(ans);

//        int arr[]={1,0,1,1,0,1,0,1};
//        int[] ans=countZerosOnes(arr);
//        System.out.println("zeroes :"+ans[0]);
//        System.out.println("ones :"+ans[1]);

//        int arr[]={1,3,-5,-6,-7,4};
//        int[] ans=sumOfPosNeg(arr);
//        System.out.println("negative sum :"+ans[0]);
//        System.out.println("positive sum :"+ans[1]);
//


//        int arr[]={10,20,20,-40};
//        int maxval=getmax(arr);
//        System.out.println(maxval);

//        boolean ans=targetvalue(arr,20);
//        System.out.println(ans);

//        int arr[]={1,2,3,4,5};
//        int ans[]=multiply10(arr);
//        for (int i:ans){
//            System.out.println(i);


//        multiply10EachElement(arr);
//        System.out.println(getAvg(arr));

    }
}





