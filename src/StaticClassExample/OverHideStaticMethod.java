package StaticClassExample;


class Superclass {
    static void staticMethod() {
        System.out.println("Static method in Superclass");
    }
}

class Subclass extends Superclass {
//    @Override // Can't write it
    static void staticMethod() {
        System.out.println("Static method in Subclass");
    }
}

public class OverHideStaticMethod {
    public static void main(String[] args) {
        Superclass obj1 = new Superclass();
        Superclass obj2 = new Subclass();
        Subclass obj3 = new Subclass();

        obj1.staticMethod();
        obj2.staticMethod();
        obj3.staticMethod();
    }
}