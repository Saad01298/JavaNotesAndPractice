package Collection.Map;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class HashMapExamples extends Thread {
    static Map<Integer,String> map = new HashMap<>();

    public void run () {
        try {
            Thread.sleep(3000);
            map.put(1, "One");
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("Child Thread");
        }
    }
    public static void main(String[] args) throws InterruptedException {

        // List to Map
        List<Integer> list = new ArrayList<>(List.of(19,2,5,3,8));
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        final int[] x = {1};
        list.stream().forEach(k->{
            hashMap.put(x[0]++, k);
        });

//        x[1] = 9; // Index 1 out of bounds for length 1
//        x = new int[]{3}; // not allowed due to final

        Iterator<Map.Entry<Integer, Integer>> itr;
        for (itr = hashMap.entrySet().iterator(); itr.hasNext();) {
            System.out.println(itr.next().getValue());
        }


        System.out.println("\n++++++++++++++++++++++++++++++\n");

        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");

        HashMapExamples hashMapExamples = new HashMapExamples();
        hashMapExamples.start();

        for (Map.Entry<Integer, String> o : map.entrySet()) {
            System.out.println(o);
            Thread.sleep(3000);
        }
        System.out.println(map);
    }
}
