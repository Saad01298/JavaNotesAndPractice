import java.util.ArrayList;
import java.util.List;

public class ABC {
    public static void main(String[] args) {
//        int n = 11;
//        int ans = leastSteps(n);
//        System.out.println(ans);



        // input = amount;
        // 0
        // arr[1,2,5,10,etc]

        // Input: N = 43 Output: 20 20 2 1

        List<Integer> listOfDenominations = new ArrayList<>(List.of(1,2,5,10,20,50,100));
        int n = 973;
        int i = listOfDenominations.size()-1;
        List<Integer> ans = new ArrayList<>();

        // direct case for denominations

        while(true) {
            if(n == listOfDenominations.get(i)) {
                ans.add(listOfDenominations.get(i));
                ans.forEach(k->System.out.print(k + ", "));
                break;
            } else if (n > listOfDenominations.get(i)) {
                n = n - listOfDenominations.get(i);
                ans.add(listOfDenominations.get(i));
            } else {
                i--;
            }
        }

    }

    static int leastSteps(int val) {

        if(val == 0)
            return 0;

        if(val == 1)
            return 1;

        if(val == 2)
            return 2;

        if(val % 2 == 0)
            return leastSteps(val/2) + 1;

        else
            return leastSteps((val-1)/2) + 2;
    }
}
