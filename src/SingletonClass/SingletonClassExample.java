package SingletonClass;

class ThreadSafeSingleton {
    private static volatile ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
        // Private constructor to prevent instantiation from outside the class
    }

    public static ThreadSafeSingleton getInstance() {
        if (instance == null) {
            synchronized (ThreadSafeSingleton.class) {
                // Double-checked locking to ensure thread safety
                if (instance == null) {
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

    // Other methods and properties can be added as needed

    public void doSomething() {
        System.out.println("Singleton instance is doing something.");
    }
}


class Last {
    private static volatile Last l;
    private Last() {}

    Last getTheOnlyObject() {
        if (l==null) {
            synchronized (Last.class) {
                l = new Last();
            }
        }
        return l;
    }
}
/*

The implementation provided uses a technique called "lazy initialization," which means that the instance of the
singleton class is created only when it is first requested. The getInstance method checks whether the instance is already
created. If it is, the existing instance is returned. If not, it creates a new instance in a synchronized block to ensure
thread safety.

 */


class IamSingleton {
    static IamSingleton iamSingleton = new IamSingleton();
    private IamSingleton () {}
    public static IamSingleton getIamSingleton () {
        return iamSingleton;
    }

    private int a;

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }
}

class Singleton {
    static Singleton singleton = new Singleton();
    private Singleton () {}

    public static Singleton getSingleton () {
        return singleton;
    }

    private int a;

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

}
public class SingletonClassExample {
    public static void main(String[] args) {
        IamSingleton iamSingleton = IamSingleton.getIamSingleton();
        iamSingleton.setA(2);
        System.out.println(iamSingleton.getA());

        IamSingleton iamSingleton2 = IamSingleton.getIamSingleton();
        System.out.println(iamSingleton2.getA());
        iamSingleton2.setA(3);
        System.out.println(iamSingleton.getA());

        System.out.println("-----------------------------------");
        Singleton singleton1 = Singleton.getSingleton();
        singleton1.setA(4);
        System.out.println(singleton1.getA());

        Singleton singleton2 = Singleton.getSingleton();
        singleton2.setA(5);
        System.out.println(singleton1.getA());

        Singleton.singleton.setA(12);
        System.out.println(singleton1.getA());
    }
}
/*

class Singleton {
    static Singleton singleton = new Singleton();
    private Singleton () {}

    public static Singleton getSingleton () {
        return singleton;
    }

    private int a;

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }
}*/






class AnotherS {
    static private AnotherS s = new AnotherS();
    int a;
    private AnotherS() {

    }

    static AnotherS getInstance() {
        return s;
    }


}






















