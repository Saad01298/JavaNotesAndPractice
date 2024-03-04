package Coding.LoveBabbar;

public class Array17BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int [] arr =  new int[]{7,6,5,4,3,2,1,10};
        int minNumber = Integer.MAX_VALUE, minIndex = arr.length-1;
        int maxNumber = Integer.MIN_VALUE, maxIndex = 0;
        int ans = 0;

        // move i from 0 to n-1, and find the smallest number's index
        for (int i = 0; i < arr.length; i++) {
            if (minNumber>arr[i]) {
                minNumber = arr[i];
                minIndex = i;
            }
        }

        // then move j from i+1 to n-1, and find max value
        for (int i = minIndex+1; i < arr.length; i++) {
            if (maxNumber<arr[i]) {
                maxNumber = arr[i];
                maxIndex = i;
            }
        }

        // subtract them
        if (maxIndex != 0) {
            ans = maxNumber-minNumber;
        }

        System.out.println(ans);
    }
}
