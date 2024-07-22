package Iterators;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("one");
        list.add("two");
        list.add("three");
        list.add("four");

        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {
            String value = iterator.next();
            if (value.equals("two")) {
                iterator.remove(); // This will not cause ConcurrentModificationException
            }
            list.remove(value); // This will cause ConcurrentModificationException
        }

        System.out.println(list); // Output will be [one, three, four]
    }
}
