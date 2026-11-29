package BinarySearch;

import java.util.Scanner;

public class SqaureRootBinary {
    static int SquareRoot(int n){
        int s=1;
        int e=n;
        int ans=-1;
        if (n==0){
            return 0;
        }
        while (s<=e){
            int mid=s+(e-s)/2;
            if (mid==n/mid){
                return mid;
            } else if (mid>n/mid) {
                e=mid-1;
            }
            else {
                ans=mid;
                s=mid+1;
            }
        }
        return ans;
    }
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Valid Number : ");
        int ValidNumber=sc.nextInt();
        
        System.out.println(SquareRoot(ValidNumber));

    }
}
