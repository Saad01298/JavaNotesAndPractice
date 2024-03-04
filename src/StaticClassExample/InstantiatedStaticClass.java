package StaticClassExample;
public class InstantiatedStaticClass {
    public static void main(String args[]) {
        try {
            InnerClass1 inner1 = (InnerClass1) InnerClass1.class.newInstance();
            InnerClass2 inner2 = new InstantiatedStaticClass.InnerClass2();
            InnerClass3 inner3 = new InnerClass3();
            inner1.test();
            inner2.test();
            inner3.test();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    // inner class
    static class InnerClass1 {
        public void test() {
            System.out.println("Welcome To InnerClass1");
        }
    }
    static class InnerClass2 {
        public void test() {
            System.out.println("Welcome To InnerClass2");
        }
    }
    static class InnerClass3 {
        public void test() {
            System.out.println("Welcome To InnerClass3");
        }
    }
}

/*
A static inner class can be instantiated without the need for an instance of the outer class. In general, an Inner class is a part
of nested class, called Non-static nested classes in Java. The types of inner classes are member inner class, anonymous inner class,
and local inner class.

 */