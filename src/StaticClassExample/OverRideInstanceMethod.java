package StaticClassExample;



class InstanceSuperclass {
    void instanceMethod() {
        System.out.println("Instance method in Superclass");
    }
}

class InstanceSubclass extends InstanceSuperclass {
    @Override
    void instanceMethod() {
        System.out.println("Instance method in Subclass");
    }
}

public class OverRideInstanceMethod {
    public static void main(String[] args) {
        InstanceSuperclass obj1 = new InstanceSuperclass();
        InstanceSuperclass obj2 = new InstanceSubclass();
        InstanceSubclass obj3 = new InstanceSubclass();

        // Calling instanceMethod using superclass reference
        obj1.instanceMethod(); // Output: Instance method in Superclass

        // Calling instanceMethod using superclass reference assigned with subclass object
        obj2.instanceMethod(); // Output: Instance method in Subclass

        // Calling instanceMethod using subclass reference assigned with subclass object
        obj3.instanceMethod(); // Output: Instance method in Subclass


    }
}
