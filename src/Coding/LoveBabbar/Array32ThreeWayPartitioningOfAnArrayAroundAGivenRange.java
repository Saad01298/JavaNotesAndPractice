package Coding.LoveBabbar;

import java.util.Arrays;

public class Array32ThreeWayPartitioningOfAnArrayAroundAGivenRange {
    public static void main(String[] args) {
        int [] arr = new int[]{1, 14, 5, 20, 4, 2, 54, 20, 87, 98, 3, 1, 32};
        int n = arr.length, lowVal = 10, highVal = 20;

        // Initialize ext available positions for
        // smaller (than range) and greater elements
        int start = 0, end = n - 1;

        // Traverse elements from left
        for (int i = 0; i <= end;) {

            // If current element is smaller than
            // range, put it on next available smaller
            // position.

            if (arr[i] < lowVal) {

                int temp = arr[start];
                arr[start] = arr[i];
                arr[i] = temp;
                start++;
                i++;
            }

            // If current element is greater than
            // range, put it on next available greater
            // position.
            else if (arr[i] > highVal) {

                int temp = arr[end];
                arr[end] = arr[i];
                arr[i] = temp;
                end--;
            }

            else
                i++;
        }
        Arrays.stream(arr).forEach(k1->System.out.print(k1+" "));
    }
}
