package ArraysPractice;

public class arrayManupulation {
    static void reverseArray(int []arr){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<=j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for (int k:arr) {
            System.out.println(k);
        }

    }
    static void shiftBy1(int arr[]){
        // step1: store last value
        int n=arr.length;
        int temp=arr[n-1];
        // step 2: shift all vL OF ARRRY
        for (int i=n-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        // step 3: temp ki val ko zero ind par copy
        arr[0]=temp;
        for (int k:arr){
            System.out.print(k+" ");
        }

    }

    static void printAlternate(int arr[]){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while (i<=j){
            if(i==j){
                System.out.println(arr[i]);
                return;
            }
            else {
                //i<j
                System.out.println(arr[i]);
                i++;
                System.out.println(arr[j]);
                j--;
            }

        }
    }
    static void main() {
        int arr[]={1,2,3,4,5,};
        printAlternate(arr);

//        int []arr={1,2,3,4,5,6};
//        shiftBy1(arr);
//        int []arr={1,2,3,4,5,6};
//        reverseArray(arr);


    }
}
