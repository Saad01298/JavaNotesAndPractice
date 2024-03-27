package Interview;

interface Person {
    int getAge(int age);
}

class Student{

    static int myAgeIs(int x) {
        return x;
    }

    int myFriendAge(int y) {
        return y;
    }

}

public class ForMedium {
    public static void main(String[] args) {
        Person p1 = Student :: myAgeIs;
        Person p2 = new Student() :: myFriendAge;

        int age1 = p1.getAge(28);
        int age2 = p2.getAge(27);
        System.out.println(age1);
        System.out.println(age2);
    }
}