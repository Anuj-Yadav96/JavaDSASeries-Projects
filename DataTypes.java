public class DataTypes {
    static void main(){

//        long num=1234567899;
//        int x=(int)num;         // expilcit type conersion jabaradasti
//        System.out.println(x);



        byte num1=127;
        System.out.println(num1);

        long newnum=num1;
        System.out.println("newnum is :"+newnum);

        short num2=32767;
        System.out.println(num2);

        int num3=50000000;
        System.out.println(num3);

        long num4=832481743;
        System.out.println(num4);

        // floating DTS
        float num5=3.142436f;
        System.out.println(num5);

        double num6=4.231234889758587;
        System.out.println(num6);

        // other data types -- char, boolean
        boolean eligibletovote=true;
        System.out.println(eligibletovote);

        char firstchar='A';
        System.out.println("my first character is :"+(char)(firstchar+2));

    }

}
