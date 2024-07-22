import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EPAM {
    public static void main(String[] args) {

//        List<String> list = new ArrayList<>(List.of("A_1", "A_2",
//                "B_1",
//                "A_a3",
//                "C_2",
//                "B_2",
//                "A_"));
//        List<String> collect = list.stream().filter(k -> k.length() > 2).map(k -> k.substring(0, 1)).collect(Collectors.toList());
//        //System.out.print(collect);
//        HashMap<String, Integer> hashMap = new HashMap<>();
//
//        for(int i = 0 ; i < collect.size(); i++) {
//            if (hashMap.containsKey(collect.get(i))) {
//                hashMap.put(collect.get(i), hashMap.get(collect.get(i))+1);
//            } else {
//                hashMap.put(collect.get(i), 1);
//            }
//        }
//
//        System.out.print(hashMap);
//
//        Map<String, List<String>> collect1 = list.stream().filter(k -> k.length() > 2).map(k -> k.substring(0, 1))
//                .collect(Collectors.groupingBy(Function.identity()));
//        System.out.print(collect1);
//


//        { “the”, “quick”, "the", “brown”, “fox”, “quick”};

        List<String> arrayList = new ArrayList<>(List.of("the", "quick", "brown", "fox", "quick"));
        String w1 = "the";
        String w2 = "fox";
        int steps = 0;
        int sFlag = 0;
        for (int i = 0 ; i < arrayList.size(); i++) {
            if(sFlag == 1) {
                steps ++;
            }

            if(arrayList.get(i).equals(w1)) {
                steps = 0;
                sFlag = 1;
            }

            if(arrayList.get(i).equals(w2)) {
                break;
            }
        }


        System.out.println(steps);

    }
}


// Thread, Concurrency, Collections, AWS, DS & Algo, Proper Internal Working of all Maps and Sets, Future, Completable Future,
// Synchonization, Advance SQL Queries (especially joins, group and having), Internal Working of String & threads,

// Spring Batch, Pooling VS While loop?

class SingleExample {
    static final Object obj = new Object();
    private SingleExample() {

    }

    static SingleExample getInstance() {
        synchronized (obj) {
            // if instance is there then return
            // else create it and return
        }
        return null;
    }
}
