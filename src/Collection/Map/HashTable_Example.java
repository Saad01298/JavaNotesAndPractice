package Collection.Map;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

public class HashTable_Example {
    public static void main(String[] args) {
        // No need to mention the
        // Generic type twice
        Hashtable<Integer, String> ht1 = new Hashtable<>();

        // Initialization of a Hashtable
        // using Generics
        Hashtable<Integer, String> ht2
                = new Hashtable<Integer, String>();

        // Inserting the Elements
        // using put() method
        ht1.put(1, "one");
        ht1.put(2, "two");
        ht1.put(3, "three");

        ht2.put(4, "four");
        ht2.put(5, "five");
        ht2.put(6, "six");

        // Print mappings to the console
        System.out.println("Mappings of ht1 : " + ht1);
        System.out.println("Mappings of ht2 : " + ht2);

        Map<Integer, String> mapHashTable = new Hashtable<>();
        mapHashTable.put(1, "One");


        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(1,"Saad");
//        ht.put(null, "fahad"); // this will runtime error
        ht.get(1);
//        ht.get(null); this will give runtime error


        Map<Integer, String> htm = new Hashtable<>();
        htm.put(1, "Saad");
//        htm.put(null, "fahad"); // this will also give runtime error

        for (Iterator<Map.Entry<Integer, String>> ir = ht1.entrySet().iterator(); ir.hasNext();) {
            System.out.println(ir.next());
            //ht1.put(1, "Bad"); // This will not give ConcurrentModificationException because we are updating older value.
            ht1.put(5, "Good");
        }
    }
}
