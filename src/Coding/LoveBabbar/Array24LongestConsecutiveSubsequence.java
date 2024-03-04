package Coding.LoveBabbar;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class Array24LongestConsecutiveSubsequence {
    public static void main(String[] args) {
        int [] arr = new int[]{37, 36, 38, 39, 46, 41, 56, 35, 45, 44, 33, 34, 92, 43, 31, 32, 42, 47};
        int c = 1, ans = 1, num;

        // O(nlonn) & O(1)
        Arrays.sort(arr);

        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]+1==arr[i+1]) {
                c++;
                if (c > ans) {
                    ans = c;
                }
            } else {
                c = 1;
            }
        }

        System.out.println(ans);

        ///////////////////////////////////////////////////////////////////////////////////////////////
        // Better solution O(n) & O(n)
        HashSet<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            hashSet.add(arr[i]);
        }

        c = 1; ans = 1;
        for (int i = 0; i < arr.length-1; i++) {
            num = arr[i];
            hashSet.remove(num);
            if (hashSet.contains(num+1)) {
                hashSet.remove(num+1);
                num = num + 1;
                c++;
                if (ans < c) {
                    ans=c;
                }

                while (hashSet.contains(num+1)) {
                    hashSet.remove(num+1);
                    num = num + 1;
                    c++;
                    if (ans < c) {
                        ans=c;
                    }
                }
                c = 1;
            }
        }

        System.out.println(ans);
    }
}
/*
ConcurrentHashMap<Integer, Integer> concurrentHashMap = new ConcurrentHashMap<>();
        for (int i = 0; i < arr.length; i++) {
            concurrentHashMap.put(arr[i], 1);
        }

        num = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (concurrentHashMap.)
        }
 */