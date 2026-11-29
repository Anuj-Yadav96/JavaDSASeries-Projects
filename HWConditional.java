import java.util.Scanner;

public class HWConditional {

    static void main() {
        // Q1. Take input age and if he/she is eligible to vote or not .
        // System.out.println("Enter the age :");
//        Scanner sc=new Scanner(System.in);
//        int age=sc.nextInt();
//        if(age>=18){
//            System.out.println("CAN VOTE");
//        }
//        else {
//            System.out.println("CANT VOTE");

        // Q2.take input 5 subjects marks and print the overall percentage of student
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter the marks of math:");
//        int maths=sc.nextInt();
//        System.out.println("Enter the marks of physics:");
//        int physics=sc.nextInt();
//        System.out.println("Enter the marks of chemistry:");
//        int chemistry=sc.nextInt();
//        System.out.println("Enter the marks of Hindi:");
//        int Hindi=sc.nextInt();
//        System.out.println("Enter the marks of english:");
//        int enlish=sc.nextInt();
//
//        double percentage=(maths+physics+chemistry+enlish+Hindi)*100/(500.0);
//        System.out.println("THE PERCENTAGE IS :"+percentage);


        //Q3. take input a lowercase character and print its uppercase version .
//        System.out.println("Enter your lowercase character :");
//        Scanner sc= new Scanner(System.in);
//        char character=sc.next().charAt(0);
//
//        char uppercase=(char)(character-32);
//        System.out.println("THE UPPERCASE IS :"+ uppercase);

        //Q4. take input a Uppercase character and print its lowercase version .

//        System.out.println("Enter your Uppercae character :");
//        Scanner sc= new Scanner(System.in);
//        char character=sc.next().charAt(0);
//
//        char lowercase=(char)(character+32);
//        System.out.println("THE UPPERCASE IS :"+ lowercase);
//
//
        // Q5. Take input 5 subject's marks , drop the least one and calculate overall percentage considering only the top 4 marks, print it


                Scanner sc = new Scanner(System.in);
                System.out.println("Enter marks of 5 subjects:");
                int m1 = sc.nextInt();
                int m2 = sc.nextInt();
                int m3 = sc.nextInt();
                int m4 = sc.nextInt();
                int m5 = sc.nextInt();
                int min = m1;
                // least (minimum) find karna
                if (m2 < min) min = m2;
                if (m3 < min) min = m3;
                if (m4 < min) min = m4;
                if (m5 < min) min = m5;
                // total sum
                int total = m1 + m2 + m3 + m4 + m5;
                // least ko hata diya
                int newTotal = total - min;
                // percentage of best 4 (out of 400)
                double percentage = (newTotal / 400.0) * 100;
                System.out.println("Percentage (best 4 subjects) = " + percentage + "%");
            }
        }








