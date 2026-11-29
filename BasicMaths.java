public class BasicMaths {
//    static void printdigits(int num){
//        while (num!=0){
//            int digit=num%10;
//            System.out.println(digit);
//            num=num/10;
//
//        }
//
//    static void countdigits(int num){
//    int count=0;
//        while (num!=0){
//            int digit=num%10;
//            count++;
//            num=num/10;
//
//        }
//    System.out.println(count);
//
//    }

//    static void Sumofdigits(int num){
//        int sum=0;
//        while (num!=0){
//            int digit=num%10;
//            sum=sum+digit;
//            num=num/10;
//
//        }
//        System.out.println(sum);
//
//    }
// static void   palindromeNumber(int num){
//    int ans=0;
//    int originalval=num;
//    while (num!=0){
//        int digit=num%10;
//        ans=ans*10+digit;
//        num=num/10;
//
//    }
//     System.out.println(ans);
//     System.out.println(originalval);
//    if (ans==originalval){
//        System.out.println("it is a palindrome number ");
//
//    }
//    else {
//        System.out.println("It is not a palindrome number ");
//    }
    // Prime number
//    static boolean isprimeornot(int num){
//        for (int i=2;i*i<=num;i++){
//            if(num%i==0){
//                // not a prime
//                return false;
//
//            }
//        }
//        return true;


    // GCD of number
//    static int GetGCD(int a,int b){
//        // gcd(a,b)=gcd(b,a%b)
//        while (b!=0){
//            int oldvaluofb=b;
//            b=a%b;
//           a=oldvaluofb;
//        }
//        // jab mera b=0 hoga tab a ki place par gcd milega
//        int ans=a;
//        return ans;
//    }
//    // LCM OF a number
//    static int GetLCM(int a,int b){
//        int gcd=GetGCD(a,b);
//        // gcd(18,12)=6
//        int prod=a*b;
//        // prod=18*12=216
//        int lcm=prod/gcd;
//        // 216/6
//        return lcm;

    // ARMSTROMG NUMBER
//    static boolean isarmstrongnum(int num){
//        int sum=0;
//        int originalval=num;
//        while (num!=0){
//            int digit=num%10;
//            int cubeofdigit=digit*digit*digit;
//            sum=sum+cubeofdigit;
//            num=num/10;
//        }
//        if (sum==originalval){
//            return true;
//        }
//        else {
//            return false;
//        }
//
//    }
    // perfect number
//    static boolean checkperfectNumber(int num){
//        int sum=1;
//        for (int i=2;i*i<=num;i++){
//            if(num%i==0){
//                int firstfactor=i;
//                int secondfactor=num/i;
//                sum=sum+firstfactor+secondfactor;
//            }
//        }
//        if (sum==num){
//            return true;
//        }
//        else {
//            return false;
//        }
    // print all prime number 1 to n
    static boolean isprimeornot(int num) {
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                // not a prime
                return false;

            }
        }
        return true;
    }

    static void printallprime(int n){
        for (int i=2;i<=n;i++){
            boolean isprime=isprimeornot(i);
            if (isprime==true){
                System.out.println(i);
            }
        }
    }

    static void main() {
        printallprime(16);
    }
}
