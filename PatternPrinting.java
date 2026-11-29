import java.util.Scanner;

public class PatternPrinting {
    static void main() {
//        // Solid Square .
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter number :");
//        int n=sc.nextInt();
//        for (int i=1;i<=n;i++){ // ROW
//            for (int j=1;j<=n;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//        // Q1 SOLID RECATANGLE .
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter number of Row :");
//        int row=sc.nextInt();
//        System.out.println("Enter the number of Column :");
//        int column= sc.nextInt();
//
//        for(int i=1;i<=row;i++){
//            for (int j=1;j<=column;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//        int num =3;
//        for (int row=1;row<=num;row++ ){
//            for (int col=1;col<=5;col++){ // for each row -->5 column
//                System.out.print("* ");
//            }
//            System.out.println(); // move to next row
//        }

//        // TRAINGLE
//        int n=5;
//        for (int row=1;row<=5;row++){
//            for (int col=1;col<=row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        // Solid Rhombus
//        int n=5;
//        for (int row=1;row<=n;row++){
//            // for each row --> spaces , stars
//            // spaces
//            for (int col=1;col<=n-row;col++){
//                System.out.print("  ");
//
//            }
//            for (int col=1;col<=n;col++){
//                System.out.print("* ");
//            }
//            // move to next row
//            System.out.println();
//        }

//        // opposite right angle traingle
//        int n=5;
//        for (int row=1;row<=n;row++){
//            for (int col=1;col<=(n+1)-row;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        // solid pyramid

//        int n=5;
//        for (int row=1;row<=n;row++){
//            // for spaces
//            for (int col=1;col<=n-row;col++){
//                System.out.print("  ");
//            }
//            for (int col=1;col<=2*row-1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        // Inverted Solid pyramid .
//        int n=4;
//        for (int row=1;row<=n;row++){
//            for (int col=1; col<=row-1;col++){
//                System.out.print("  ");
//            }
//            for (int col=1;col<=2*n-2*row+1;col++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        // Hollow rectangle pattern .
       int n=5;
       for (int i=1;i<=n;i++){
           for (int j=1;j<=n-i;j++){
               System.out.print("  ");
           }
           for (int j=1;j<=n;j++){
               System.out.print("* ");
           }
           System.out.println();

        }
   }
}
