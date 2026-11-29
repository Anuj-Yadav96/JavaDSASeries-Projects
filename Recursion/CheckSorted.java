package Recursion;

public class CheckSorted {


        static boolean isSorted(int[] arr, int i) {

            // Base case
            if (i == arr.length - 1) {
                return true;
            }

            // Agar current element bada hai next se
            if (arr[i] > arr[i + 1]) {
                return false;
            }

            // Recursive call
            return isSorted(arr, i + 1);
        }

        public static void main(String[] args) {

            int[] arr = {1, 2, 3, 4, 5};

            boolean ans = isSorted(arr, 0);

            System.out.println(ans);
        }
    }
