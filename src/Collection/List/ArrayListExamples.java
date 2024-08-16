package Collection.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ArrayListExamples {
    public static void main(String[] args){

        List<Integer> cowal = new ArrayList<>();
        cowal.add(3);

        for (Iterator<Integer> i = cowal.iterator(); i.hasNext();) {
            System.out.println(i.next());
            cowal.add(4);
            cowal.remove(1);
        }

//        List<Integer> al = new ArrayList<>();
//        al.add(2);
//
//        // Without try{} catch() {} it will stop execution
//        try {
//            for (Iterator<Integer> it = al.iterator(); it.hasNext();) {
//                System.out.println(it.next());
//                al.add(9);
//            }
//        } catch(Exception e) {
//            System.out.println(e);
//        }


        System.out.println("");
        System.out.println("");

        // interface reference variable could point object of class that implemented it
        List<String> stringList1 = new ArrayList<>();
        stringList1.add("Mango");

//        System.out.println("Sizes");
//        int x = 4;
//        List<Boolean> lb = new ArrayList<>(x);
//        System.out.println(lb.size());
//
//        List<Boolean> forStart = new ArrayList<>();
//        forStart.add(true);
//        forStart.add(false);
//        List<Boolean> gh = new ArrayList<>(forStart);
//        System.out.println(gh.size());

        // Different constructors
        List<String> stringList2 = new ArrayList<>(3);
        List<String> stringList3 = new ArrayList<>(List.of("1", "2", "3"));
        List<String> stringList4 = new ArrayList();

        List list12 = Collections.synchronizedList(stringList3);

        List<Integer> primeNumbers = new ArrayList<>(List.of(2,3,5,7,11));
        primeNumbers.add(13);
        System.out.println(primeNumbers);

        List<Integer> morePrimeNumbers = new ArrayList<>(primeNumbers);
        morePrimeNumbers.add(17);
        morePrimeNumbers.addAll(List.of(19,23));
        System.out.println("All Prime Numbers => "+morePrimeNumbers);

        System.out.println("------------------------------------- Difference b/w add and set");
        morePrimeNumbers.set(3,29);
        System.out.println(morePrimeNumbers);

        morePrimeNumbers.add(3,167);
        System.out.println(morePrimeNumbers);

        morePrimeNumbers.remove(2); // this will shift elements left
        System.out.println(morePrimeNumbers);
        System.out.println(morePrimeNumbers.get(3));

        morePrimeNumbers.remove(3);
        System.out.println(stringList3);
        stringList3.remove("1");
        System.out.println(stringList3);

        morePrimeNumbers.add(3,7);
        System.out.println(morePrimeNumbers);

        System.out.println("~~~~~~~~~~~~~~~~~~~ Check: "+!morePrimeNumbers.isEmpty());

        List<Integer> il = new ArrayList<>();
        il.add(1);
        il.add(3);
        il.add(20);
        il.add(8);
        il.add(31);
        il.add(6);
        il.add(10);
        il.add(43);
        il.add(2);
        System.out.println(il);
        il.remove(4);
        System.out.println(il);

        List<Integer> ol = new ArrayList<>();
        ol.add(6);
        ol.add(20);

        il.removeAll(ol);
        System.out.println("After removing ol from il => "+il);

        il.clear();
        System.out.println("After clear of il => "+il);


        List<String> firstList = new ArrayList<>(List.of("Saad", "Fahad", "Umar", "Aman", "Waji", "Adnan"));
        List<String> secondList = new ArrayList<>(List.of("Saad", "Aman"));

        System.out.println(firstList);
        firstList.removeAll(secondList);
        System.out.println(firstList);
        firstList.clear();
        System.out.println(firstList);

        System.out.println(morePrimeNumbers);

        for (Integer i : morePrimeNumbers) {
            System.out.print(i + " ");
        }

        for (int i = 0; i < morePrimeNumbers.size(); i++) {
            System.out.print(" "+morePrimeNumbers.get(i));
        }

        // Iterator
        System.out.println("\nIterator Result");
        for (Iterator<Integer> iterator = morePrimeNumbers.iterator(); iterator.hasNext();) {
            System.out.print(String.valueOf(iterator.next())+" ");
        }
        
        morePrimeNumbers.stream().forEach(System.out::print);

        System.out.println("Starting");
        List<Integer> l = new ArrayList<>();
        l.add(1);
        int x = 2;

        // This will not give ConcurrentModificationException
        for (int i = 0; i < l.size(); i++) {
            System.out.println(i);
            l.add(x++);
        }

        // This will give ConcurrentModificationException
        for (Iterator<Integer> it = l.iterator(); it.hasNext();) {
            System.out.println(it.next());
            l.add(7);
        }

        // this will give ConcurrentModificationException
        l.forEach(k->{
            System.out.println(k);
            l.add(4);
        });

        // this will give ConcurrentModificationException
        l.stream().forEach(k->{
            System.out.println(k);
            l.add(4);
        });

        // this will give ConcurrentModificationException
        l.parallelStream().forEach(k->{
            System.out.println(k);
            l.add(4);
        });

        // this will give ConcurrentModificationException
        for (Integer i : l) {
            System.out.println(i);
            l.add(x++);
        }

    }
}
