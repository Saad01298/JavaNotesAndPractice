package Collection.Set;

import Collection.List.LinkedListExamples;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        Set<Integer> lhs = new LinkedHashSet<>();
        lhs.add(1);
        lhs.add(6);
        lhs.add(3);
        lhs.add(5);
        lhs.add(4);
        lhs.add(2);

        lhs.stream().forEach(k->System.out.print(k+", "));

        System.out.println("");
        Set<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(6);
        hs.add(3);
        hs.add(5);
        hs.add(4);
        hs.add(2);

        hs.stream().forEach(k->System.out.print(k+", "));

        LinkedHashSet<Integer> l = new LinkedHashSet<>();
        l.add(20);
    }
}
