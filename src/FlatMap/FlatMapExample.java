package FlatMap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

class ForFlatMap {
    int a;
    List<Integer> list;

    public ForFlatMap(int a, List<Integer> list) {
        this.a = a;
        this.list = list;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public List<Integer> getList() {
        return list;
    }

    public void setList(List<Integer> list) {
        this.list = list;
    }
}


class A {
    int id;
    String des;
    List<String> list;

    public A(int id, String des, List<String> list) {
        this.id = id;
        this.des = des;
        this.list = list;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public List<String> getList() {
        return list;
    }

    public void setList(List<String> list) {
        this.list = list;
    }
}

public class FlatMapExample {
    public static void main(String[] args) {

        List<ForFlatMap> normal = new ArrayList<>();
        normal.add(new ForFlatMap(10, List.of(1,2,3,4)));
        normal.add(new ForFlatMap(20, List.of(5,6,7,8,9)));

        System.out.println("Inside Complete List");
        normal.stream().map(k->k.getList()).flatMap(Collection::stream).forEach(System.out::print);

        List<A> list = new ArrayList<>();
        list.add(new A(1,"order 1", List.of("xx", "er", "ty", "e")));
        list.add(new A(2,"order 2", List.of("ur", "er", "s", "e")));
        list.add(new A(3,"order 3", List.of("oo", "ty")));
        list.add(new A(4, "order 4", List.of("as", "oo", "qw")));

        System.out.println("\nCheck it");
        list.stream().map(l->l.getList()).flatMap(Collection::stream).filter(l->l.length()>1).forEach(k->System.out.print(k+" "));


        List<String> listF = list.stream()
                .map(a -> a.getList())
                .flatMap(Collection::stream)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.print("\n");
        listF.stream().forEach(k->System.out.print(k+" "));
    }
}
