public class StringsPractice {
    // count vowels in a string
//    static int countvwels(String str){
//        int count=0;
//        int length=str.length();
//
//        for (int i=0;i<=length-1;i++){
//            char ch[]=str.toCharArray();
//            if (ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u'||ch[i]=='A'||ch[i]=='E'||ch[i]=='I'||ch[i]=='O'||ch[i]=='U'){
//               count++;
//
//            }
//
//        }
//        return count;

    // reverse a string
    static String reversestring(String str) {
        String reverse = "";
        int n = str.length();
        for (int i = n - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            reverse = reverse + ch;
        }
        return reverse;

    }
    // print palindrome
    static boolean ispalindrome(String str){
        String original=str;
        String reverse=reversestring(original);
        // compare
        for (int i=0;i<=original.length()-1;i++){
            char ch1=original.charAt(i);
            char ch2=reverse.charAt(i);
            if (ch1!=ch2){
                return false;
            }

        }
        // loop se bahar tabhi aaunga
        // jab saare character match kar rhe honge
        // iska matalb return true hoga
        return true;
    }

    static void main() {
        System.out.println(ispalindrome("racecar"));
    }



        // print each char of string
//        String name ="Anuj";
//        char ch[]=name.toCharArray();
//        for (char character: ch){
//            System.out.println(character);
//        }
        // count lenght of string without lenght .
//        String name="Anuj ";
//        char ch[]=name.toCharArray();
//        int lenght=ch.length;
//        System.out.println(lenght);


}
