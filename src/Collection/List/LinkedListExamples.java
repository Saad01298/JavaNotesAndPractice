package Collection.List;

import java.util.*;

public class LinkedListExamples {
    public static void main(String[] args) {
        List<Integer> li = new LinkedList<>();
        li.add(2);
        li.add(9);
        li.add(3);
        li.add(6);
        li.add(1);

        List<Integer> al = new ArrayList<>();
        al.add(9);
        al.add(1);

        li.removeAll(al); // ArrayList in List's removeAll
        System.out.println("Current li => "+li);

        Set<Integer> s = new HashSet<>();
        s.add(2);
        s.add(6);

        li.removeAll(s); // HashSet in List's removeAll
        System.out.println("Current li => "+li);


        List<Integer> list = new LinkedList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();


        list.add(3);
        list.add(3);
        list.add(3);
        list.add(4);
        list.add(1,10);
        list.add(0,20);
        System.out.println(list);
        list.set(0, 3);
        System.out.println(list);

        System.out.println("~~~~~~~~~~~~~~~~~~~");

        linkedList.add(23);
        linkedList.add(12);
        linkedList.addLast(10);
        linkedList.add(23);
        linkedList.add(23);

        System.out.println(linkedList);

        System.out.println("------------------5555555555555555-------------------");
        list.add(0,11);
        System.out.println(list);


        list.add(2, 29);
        System.out.println("-------");
        System.out.println(list);

        list.set(2,17);
        System.out.println("---Set----");
        System.out.println(list);

        linkedList.addFirst(10);
        System.out.println(linkedList);

        System.out.println(linkedList);
        System.out.println(list);

        linkedList.remove();
        System.out.println(linkedList);
        linkedList.remove(2);
        System.out.println(linkedList);
        linkedList.removeFirstOccurrence(23);
        System.out.println(linkedList);
        linkedList.removeLastOccurrence(23);
        System.out.println(linkedList);
        //linkedList.clear();
        linkedList.removeAll(list);

        System.out.println(linkedList);
        System.out.println(list);

        System.out.println(linkedList.get(2));




    }
}
