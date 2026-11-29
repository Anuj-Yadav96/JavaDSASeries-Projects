import java.util.Scanner;

public class arrays {
    static void main() {
//        // Declaration
//        int arr[];
//        // Allocation
//        arr=new int[5];
//        // initialization
//        int brr[]={1,2,3,5,6,7};
//        int n=brr.length;
//        for (int val:brr){
//            System.out.println(val );
//        }

        // taking input in arrays

//        int arr[]=new int[5];
//        Scanner sc= new Scanner(System.in);
//        int n=arr.length;
//        for (int i=0;i<=n-1;i++){
//            System.out.println("provide input for index "+i);
//            arr[i]=sc.nextInt();
//
//        }
//        System.out.println("your arrays conatins :");
//
//        for (int val: arr){
//            System.out.println(val);
//        }


        // total sum of elements
//        int arr[]={10,20,30,40,50};
//        int sum=0;
//        int n=arr.length;
//        for (int i=0;i<=n-1;i++){
//            sum=sum+arr[i];
//        }
//        System.out.println("the sum is :"+sum);
        // multiplication of elements
//        int arr[]={2,3,10,20};
//        int multiplication=1;
//        int n=arr.length;
//        for (int i=0;i<=n-1;i++){
//            multiplication=multiplication*arr[i];
//        }
//        System.out.println("the multiplication  is :"+multiplication);
//

        // find max value in array..
//        int arr[]={4,2,-5,21,15};
//        int max=arr[0];
//        int n=arr.length;
//        for (int i=1;i<=n-1;i++){
//            if(arr[i]>=max){
//                max=arr[i];
//            }
//
//        }
//        System.out.println("MAX:"+max);
        // find the min value
        int arr[]={3,2,-5,21,10};
        int min=arr[0];
        int n = arr.length;
        for (int i = 1; i <= n -1;i++){
            if(arr[i]<=min){
                min=arr[i];
            }

        }
        System.out.println("min :"+min);


    }

}
