import java.util.Scanner;

public class Conditionals {
    static void main() {
//        int dailypractice=12;
//        if (dailypractice>=10){
//            System.out.println("Good consistency !");
//        }
//        Scanner sc= new Scanner(System.in);
//        System.out.println("Enter marks:");
//        int marks=sc.nextInt();
//
//        if(marks>=50){
//            System.out.println("pass");
//        }
//        else {
//            System.out.println("fail");
//        }
//        int accuracy=78;
//        if(accuracy>=90){
//            System.out.println("excellent");
//        } else if (accuracy>=75) {
//            System.out.println("good");
//
//        } else if (accuracy>=60) {
//            System.out.println("average");
//
//        }
//        else{
//            System.out.println("Needs Improvements");
//        }
//        int day=3;
//        if(day==1){
//            System.out.println("Monday");
//        }
//        else if (day==2) {
//            System.out.println("Tuesday");
//
//        }
//        else if (day==2) {
//            System.out.println("Tuesday");
//
//        }
//        else if (day==3) {
//            System.out.println("Wednesday");
//
//        }
//        else if (day==4) {
//            System.out.println("Thursday");
//
//        }
//        else if (day==5) {
//            System.out.println("Friday");
//
//        }
//        else if (day==6) {
//            System.out.println("Saturday");
//
//        }
//        else if (day==7) {
//            System.out.println("Sunday");
//
//        }
        // Nested If-else

//        boolean hasSubscription =true;
//        int solvedProblems=200;
//
//        if(hasSubscription){
//            if(solvedProblems>=200){
//                System.out.println("unlock advanced sheet");
//            }
//            else {
//                System.out.println("practice more problems");
//            }
//        }
//        else {
//            System.out.println("upgrade to premium");
//        }
                 // TERNARY OPERATORS
//        int streakdays=35;
//        String status=(streakdays>=30)?"consistent":"irregular";
//        System.out.println(status);
//        int age=20;
//        int ans = (age>=21) ? 22:12;
//        System.out.println(ans);

        // SWITCH STATEMENT
        System.out.println("ENTER THE DAY");
        Scanner sc= new Scanner(System.in);
        int day =sc.nextInt();

        switch (day){
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Sunnday");

        }


    }
}
