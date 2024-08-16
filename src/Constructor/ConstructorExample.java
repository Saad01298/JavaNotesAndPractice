package Constructor;

class Sample {
    int s;

    Sample() {

    }

    void getData() {
        System.out.println("Hello Bro");
    }

}
class Rich extends Sample {
    Rich() {
        super.getData();
        Sample.super.s;
    }
}

class A {
    static {
        System.out.println("A Static Initializer");
    }

    {
        System.out.println("A Instance Initializer");
    }

    A() {
        System.out.println("A Constructor");
    }

    A(int a) {
        System.out.println("Value passed = "+a);
    }

}

class B extends A {
    static {
        System.out.println("B Static Initializer");
    }

    {
        System.out.println("B Instance Initializer");
    }

    B() {
        super(2); // remove this and see result
        System.out.println("B Constructor");
    }
}




class Cons{
    Cons() { // can't be void or int or final or static or synchronized

    }
    void Cons () {

    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Rich r = new Rich();
//        Cons c = new Cons();
//        // c.Cons(); // you cannot call a constructor explicitly more than once for the same object
//
//        B b = new B();
    }
}
