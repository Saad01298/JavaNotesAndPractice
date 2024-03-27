package StaticClassExample;


class Superclass {
    static void staticMethod() {
        System.out.println("Static method in Superclass");
    }
}

class Subclass extends Superclass {
    static void staticMethod() {
        System.out.println("Static method in Subclass");
    }
}

public class OverHideStaticMethod {
    public static void main(String[] args) {
        Superclass obj1 = new Superclass();
        Superclass obj2 = new Subclass();
        Subclass obj3 = new Subclass();

        // Calling staticMethod using superclass reference
        obj1.staticMethod(); // Output: Static method in Superclass

        // Calling staticMethod using superclass reference assigned with subclass object
        obj2.staticMethod(); // Output: Static method in Superclass

        // Calling staticMethod using subclass reference assigned with subclass object
        obj3.staticMethod(); // Output: Static method in Subclass
    }
}