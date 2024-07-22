package CollectionInterface.Map;

import java.util.*;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
//        return age == person.age && Objects.equals(name, person.name); default implementation
        return age == person.age; // our implementation
    }

    @Override
    public int hashCode() {
//        int r = Objects.hash(name, age); // default implementation which can handle most of the collisions but not all
        int r = Objects.hash(age); // our implementation which might not handle many of the collisions
        return r;
    }
}
public class HashMapExamples {
    public static void main(String[] args) {

        String s3 = "FB"; // Hash code: 2236
        String s4 = "Ea"; // Hash code: 2236

        System.out.println(s3.hashCode() == s4.hashCode()); // true



        Person p3 = new Person("Bob", 25);
        Person p4 = new Person("Carol", 25);

        System.out.println(p3.hashCode() == p4.hashCode());

        HashMap<Person, Integer> p = new HashMap<>();
        p.put(p3, 1);
        p.put(p4, 2);

        System.out.println(p.get(p3));

        String s1 = "Hello";
        String s2 = new String("Hello"); // s1 and s2 are different objects.

//        String s1 = "Hello";
//        String s2 = "Hello"; // s1 and s2 are same objects.

        HashMap<String, String> maep = new HashMap<>();
        maep.put(s1, "World");
        maep.put(s2, "Saad");
        System.out.println(maep.get(s1));

        System.out.println("Bye Tata");

        Map<String, Integer> map = new HashMap<>(Map.of("asd", 3, "qsawe", 4, "tyu", 10));

        Iterator iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next()+" ");
        }

        System.out.print("\n");
        map.forEach((m,n) -> {
            if (m.length()>4)
                System.out.print(m+" -> "+n);
        });

        map.get("asd");
        map.put("asd", 90);
        map.put(null, 34);

        System.out.println();
        for (Map.Entry <String, Integer> m : map.entrySet()) {
            System.out.println(m.getKey() + "::" + m.getValue());
        }
    }
}
