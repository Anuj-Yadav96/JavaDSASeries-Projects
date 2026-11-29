package Recursion.RIVISIONSELF;

public class SubSequence {


        static void printSubsequences(
                String str,
                int index,
                StringBuilder current
        ) {

            // Base case:
            // Saare characters process ho gaye
            if (index == str.length()) {
                System.out.println("\"" + current + "\"");
                return;
            }

            char ch = str.charAt(index);

            // Choice 1: Current character ko include karo
            current.append(ch);

            printSubsequences(str, index + 1, current);

            // Backtracking:
            // Include kiya hua character hatao
            current.deleteCharAt(current.length() - 1);

            // Choice 2: Current character ko exclude karo
            printSubsequences(str, index + 1, current);
        }

        public static void main(String[] args) {

            String str = "abc";

            printSubsequences(
                    str,
                    0,
                    new StringBuilder()
            );
        }

}
