public class Methods {
//    // Declaration / defination
//    static void print2KaTable(){
//        for (int i=1;i<=10;i++){
//            System.out.println("-->"+2*i);
//        }
//    }
//    static void main() {
//        System.out.println("Hi ");
//        print2KaTable();  // METHOD CALL
//        System.out.println("BYE ");
//
//    }


//    static void sum(){
//        int x=1;
//        int y=3;
//        System.out.println("SUM OF X AND Y IS X+Y="+ (x+y));
//    }
//
//    static void main() {
//        sum();
//
//    }


           // ARGUMENT  and parameters


//    static void printsum(int x,int y){
//        System.out.println("SUM :"+(x+y));
//    }
//    static void main() {
//        printsum(3,5);
//
//    }

        // same method name allows with conditions
//    static int add(int p, int q){
//        int add=p+q;
//        return add;
//    }
//    static int add(int p, int q,int r){
//        int sum=p+q+r;
//        return sum;
//    }
//
//    static void main() {
//        int ans1=add(1,2);
//        int ans2=add(1,2,3);
//        System.out.println("ans1: "+ans1);
//        System.out.println("ans2:"+ans2);
//    }
    static void solve(int num){
        System.out.println(num);
        num=num*10;
        System.out.println(num);
    }
    static void main() {
        int num=5;
        System.out.println(num);
        solve(num);
        System.out.println(num);
    }
}
