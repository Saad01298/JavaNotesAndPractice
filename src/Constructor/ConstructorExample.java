package Constructor;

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

}

class B extends A {
    static {
        System.out.println("B Static Initializer");
    }

    {
        System.out.println("B Instance Initializer");
    }

    B() {
        System.out.println("B Constructor");
    }
}




class Cons{
    Cons() { // can't be final or static or synchronized

    }
//    int Cons () {
//        return 1;
//    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Cons c = new Cons();
        // c.Cons(); // you cannot call a constructor explicitly more than once for the same object

        B b = new B();
    }
}
