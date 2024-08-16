package StaticClassExample;

class Parent {
    static int y = 4;
}

class Child {
    static int y;
    static
    {
        y = 6;
    }
    static class fg {
        int g = 3;
        static void method() {
            int x = 6;
        }

        void me() {

        }
    }
}

public class AnotherExample {

    public static void main(String[] args) {

        Child child = new Child();
        System.out.println(child.y);
    }
}


