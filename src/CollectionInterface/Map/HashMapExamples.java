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
        System.out.println("I am equals");
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return name.equals(person.name);
    }

    @Override
    public int hashCode() {
        System.out.println("I am hashCode");
        int r = Objects.hash(age); // our implementation which might not handle many of the collisions
        return r;
    }
}
public class HashMapExamples {
    public static void main(String[] args) {

        Map<Person, Integer> hashMap4 = new HashMap<>();
        Person e1 = new Person("Sadiq", 25);
        Person e2 = new Person("Saad", 25);

        hashMap4.put(e2, 20);
        Integer put = hashMap4.put(e1, 98);
        System.out.println(put);
        System.out.println(hashMap4.size());

        hashMap4.get(e2);

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++");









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
