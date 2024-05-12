package Coding.Other;

public class SecondLargest {
    public static void main(String[] args) {
        int arr [] = new int[]{17,2,30,6,5};

        int flag = 0;
        int max;
        int maxi = 0;
        int sm [] = new int [2];
        int val = 0;

        while(val < 2) {

            max = Integer.MIN_VALUE;

            for (int i = 0; i < arr.length; i++) {
                if(max < arr[i]) {
                    max = arr[i];
                    maxi = i;
                }
            }

            sm[val++] = max;
            arr[maxi] = Integer.MIN_VALUE;

        }

        System.out.println(sm[1]);
    }
}
