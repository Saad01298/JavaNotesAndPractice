package StaticClassExample;

interface abs {

}

class asd {
    int b = 2;
    static int getData() {
        int a = 3;
        // b=3; // uncomment and see

        asd v = new asd();
        System.out.println("Result => "+v.b*a);

        return 1;
    }
}

class A {
    public int a;

    static int b = 4;
    static int getData() {
        return 6;
    }

    A() {
        a=3;
    }

    // A.B.C c = new B.C();  // if C is not static, then this is error

    static class B {
        A obj = new A();
        //obj.a =  4;     //error

        int s = 5;
        static int p = 4;

        int getDd() {return s;}
        static int getD() {return 1;}


        class C {
            int c = 5;
            protected int g = 6;

            public int getC() {
                return c;
            }

            static void method() {}
        }

        C obj1 = new C();
        // obj1.getC();     // error
    }
}

public class StaticClassExample {
    public static void main(String[] args) {

//        asd.getData();

        A.B b = new A.B();
//        b.s = 5;
//        b.obj1.c = 5;
//        b.obj1.g = 2;    // Can't access private
//        b.obj.a = 3;
        int d = b.getDd();
        System.out.println(d);

        int p = A.B.p;


        // Accessing static through object
        A a = new A();
        System.out.println(a.getData());

        int b1 = a.b;
        System.out.println(b1);
    }
}
