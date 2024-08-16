import java.util.*;

public class NaggaroInterview {
    public static void main(String[] args) {


        // [1,2,3,4,5]
        //2nd largest elemnt
        //O(n)

        //kth largest element
        // O(nlogk)


        List<Integer> list = new ArrayList<>(List.of(1,5,12, 9, 3, 6));
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); // maxHeap
        for (int i = 0; i < list.size(); i++) {
            pq.add(list.get(i));
        }

        int ans = 0;
        for (int i = 0; i < 2; i++) {
            ans = pq.poll();
        }

        //System.out.println(ans);

        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Saad");
        hashMap.put(2, "Fahad");
        hashMap.put(3, "Bharat");
        hashMap.put(4, "Aman");
        hashMap.entrySet().stream().sorted((k1, k2) -> k1.getValue().compareTo(k2.getValue())).forEach(System.out::println);

        getLength("Saad");
//        assertThrows(getLength(null), new Exception());

        //benefit of immutable

        // index in RDBMS

        // train booking concurreny
        Object obj = new Object();
        synchronized (obj) {
            // get status
            // insert it
        }

        //@Version

        // API1 , API2

        // String s = new String("anything");

//        equals and hashCode

        //HashSet<Person>

        // sql and oracle db connect togather

        // distributed tracnsaction

        // order done -> payment fails (distributed transactions)

        // RateLimiter

        // concurrency and mutithreading

        // list.parallelStream() // forkJoinPool

        // RDBMS vs Object Storage

        // Composition and aggregation

        // MongoDB sharding

        // A and B (get A's unique)

        // disadtantage of stored procedure

        // sql SP in postgres

        // docker file and docker compose file

        // mvn lifecycle

        // mvn unit and integration test

        // class with Generic Primitive type
    }

    public static int getLength(String name) {
        return name.length();
    }
}


