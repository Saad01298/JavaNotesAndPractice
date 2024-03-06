package EnumExample;

enum Days {
    Monday, Tuesday, Wednesday, etc, asjd, Saad, hurrra
}

public class EnumExample {
    public static void main(String[] args) {
        System.out.println(Days.valueOf("etc"));
        System.out.println(Days.Monday);
        System.out.println(Days.valueOf(""));

    }
}
