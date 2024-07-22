import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EPAMC {
    public static void main(String[] args) {
        String str = "123454321";

        boolean palindrome = isPalindrome(str);
        System.out.println(palindrome);


        List<Integer> list = new ArrayList<>(List.of(1,12,3,5,2));
        Integer integer = list.stream().sorted().skip(list.size() - 2).collect(Collectors.toList()).get(0);
        System.out.println(integer);
    }

    static boolean isPalindrome(String str) {

        int i = 0;
        int j = str.length()-1;
        while(i<=j) {
            if(str.charAt(i)!=str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        } 
        return true;
    }
}
