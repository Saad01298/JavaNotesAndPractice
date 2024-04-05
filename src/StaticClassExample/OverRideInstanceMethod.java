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

        obj1.instanceMethod();
        obj2.instanceMethod();
        obj3.instanceMethod();
    }
}
