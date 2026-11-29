package linearmethodQuetions;

public class pivotindext {
    static int pivotIndex(int[] arr) {
        int n = arr.length;

        if (arr[0] <= arr[n - 1]) {
            return n - 1; // array rotate nahi hua
        }
        int s = 0;
        int e = n - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (mid < n - 1 && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            if (arr[mid] >= arr[0]) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }

        return -1;
    }

    static void main() {
        int[] arr={5,6,7,2,1,0};
        System.out.println(pivotIndex(arr));

    }
}
