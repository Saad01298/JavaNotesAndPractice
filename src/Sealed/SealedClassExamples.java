package Sealed;

sealed class A permits B, C {

}
final class B extends A {

}

non-sealed class C extends  A {

}

//class D extends B {
//
//}

class E extends C {

}

//final class F extends A {
//
//}

public class SealedClassExamples {
    public static void main(String[] args) {

    }
}
