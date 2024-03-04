package Coding.LoveBabbar;

import java.util.ArrayList;
import java.util.HashMap;

public class Array18CountPairsWithGivenSum {
    public static void main(String[] args) {
        int [] arr = new int[]{1, 5, 7, -1};
        int sum = 6, k = 0, count = 0;
        ArrayList<Integer> arrayList = new ArrayList<>();

        HashMap<Integer, ArrayList<Integer>> hashMap = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            k = 0;
            if (hashMap.containsKey(arr[i])) {
                arrayList = hashMap.get(arr[i]);
                for (int j = 0; j < arrayList.size(); j++) {
                    if (arrayList.get(j)<i)
                        count++;
                }

            }

            if (hashMap.containsKey(sum-arr[i])) {
                arrayList = hashMap.get(sum-arr[i]);
                arrayList.add(i);
                hashMap.put(sum-arr[i],arrayList);
            } else {
                arrayList = new ArrayList<>();
                arrayList.add(i);
                hashMap.put(sum-arr[i],arrayList);
            }
        }

        System.out.println(count);
    }
}
