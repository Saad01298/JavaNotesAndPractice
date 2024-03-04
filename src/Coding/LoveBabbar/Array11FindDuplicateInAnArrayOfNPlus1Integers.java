package Coding.LoveBabbar;

import java.util.ArrayList;
import java.util.List;

public class Array11FindDuplicateInAnArrayOfNPlus1Integers {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>(List.of(1,2,4,3,4));
        int swap;
        for (int i = 1; i < arrayList.size(); i++) {
            swap = arrayList.get(0);
            arrayList.set(0, arrayList.get(i));
            arrayList.set(i, swap);
        }

        System.out.println(arrayList.get(0));
    }
}
