package SortingAlgorithms;

public class SortingAlgo {


    static void bubblesort(int []arr){
        int n=arr.length;
        for (int i=0;i<n-1;i++){
            for (int j=0;j<n-i-1;j++){
                if (arr[j]>arr[j+1]){
                    // Swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }


    }
    static void selectionsort(int []arr){
        int n=arr.length;
        for (int i=0;i<n-1;i++){ // outer loops for rounds
            int minIndex=i;
            for (int j=i+1;j<n;j++){  // comparison arr[j] and arr[minIndex]
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
            }
            // JAB MERA COMPARISON COMPLETE HO JAYEGA TO MAI MIN INDEX WALI VALU KO CORRECT POSIN PR SWAP KR DUNGA
            // swap arr[i],arr[minIndex]
            int temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;
        }

    }
    static void insertionsort(int []arr){
        int n=arr.length;
        for (int i=1;i<n;i++){
            int curr=i;
            int pre=i-1;
            int currentValue=arr[i];
            // shifting
            while (pre>=0 &&currentValue<arr[pre]){
                arr[pre+1]=arr[pre];
                pre--;
            }
            // ab hamre pass ek khali jagah aa chuki hai .
            // place the current value
            arr[pre+1]=currentValue;


        }

    }

    static void main() {
        int arr[]={6,5,1,3,4,2};
        insertionsort(arr);
        //selectionsort(arr);
        //bubblesort(arr);
        System.out.println("printing the array :");
        for (int value: arr){
            System.out.print(value+" "  );

        }

    }





}
