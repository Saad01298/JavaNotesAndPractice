package Interview.ImportantQuestion;

import java.io.IOException;

interface A {
    default void getD() {System.out.println("getD from A");}
    default void fun () {
        System.out.println("Interface A");
    }

    default void fun3 () {
        System.out.println("Interface A fun3");
    }

    void fun2 ();
}

interface B extends A {
    default void fun () {
        System.out.println("Interface B");
    }
}

class C {
    void fun (String a) {
        System.out.println("Class C");
    }
}

class D extends C {
    void fun (int a) {
        System.out.println("Class D");
    }
}

class E implements A {
    public void fun() {                 // if not public, then error
        System.out.println("Class E because overrided");
    }

    public void getD(int a) {System.out.println("From E getD");}

    @Override
    public void fun2() {
        System.out.println("Class E fun 2");
    }
}


public class ImportantQuestion {
    public static void main(String[] args) {
        A a = new E();
        a.fun();
//        a.getD(1);
        a.getD();
        a.fun2();
        a.fun3();

        E e = new E();
        e.getD();
        e.getD(1);
        e.fun3();

        A a1 = new A() {
            @Override
            public void fun2() {
                System.out.println("GGGGG");
            }
        };
        a1.fun2();
        a.fun2();

        System.out.println("-----------------1-----------------");

        B b = new B() {
            @Override
            public void fun2() {
                System.out.println("Overrided in B");
            }
        };
        b.fun2();


        System.out.println("----------------2------------------");

        C c = new D();
        c.fun("1");

        D d = new D();
        d.fun(1);
        d.fun("1");

        System.out.println("----------------3------------------");

        A a2 = new E();
        a2.fun3();
        a2.fun();
        a2.fun2();
        a2.getD();

    }
}
