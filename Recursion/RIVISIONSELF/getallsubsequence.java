package Recursion.RIVISIONSELF;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class getallsubsequence {
    // Print All Subsequences of a String
    //Input: "abc". Output me "", "a", "b", "c", "ab", "ac", "bc", "abc" jaise sab subsequences print karo.

    static void getAllSubSequences(String s, int index, StringBuilder output, List<String> ans){
        // base case
        if (index>=s.length()){
            // subsequence ready hai .
            String subsequence= output.toString();
            ans.add(subsequence);
            return;
        }
        // ek case hum solve karenge baki recursion sambhal lega

        // include exclude pattern
        char ch=s.charAt(index);

        // include
        output.append(ch);
        getAllSubSequences(s,index+1,output,ans);

        // exclude
        output.deleteCharAt(output.length()-1); // exclude ke liye uss character ko delete bhee to krna hai jo include me aa
        getAllSubSequences(s,index+1,output,ans);// me aa gya tha usko saaf karke jayenge excl me
    }

    static List<String> powerSet(String s){
        List<String> ans= new ArrayList<>();
        StringBuilder output=new StringBuilder();
        int index=0;


        getAllSubSequences(s,index,output,ans);
        Collections.sort(ans);
        return ans;
    }

    public static void main(String[] args) {
        String s="abc";

        List<String> a=powerSet(s);
        System.out.println(a);
    }


}
