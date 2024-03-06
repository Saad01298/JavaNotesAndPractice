package Interview;

class Employee {
    public void method () {
        System.out.println("Employee");
    }
    public static void method1 () {
        System.out.println("Employee 1");
    }
}

class A extends Employee {
    public void method (int a) {
        System.out.println(a);
    } // Overloading

    public static void method1() {
        System.out.println("Class A hide"); // hide
    }
}

class B extends Employee {
    public void method () {
        System.out.println("Class B"); // Override
    }
}

public class Interview {
    public static void main(String[] args) {
        Employee e3 = new Employee();
        Employee e1 = new A();
        A ea1 = new A();
        Employee e2 = new B();
        B eb2 = new B();

        e3.method();
        Employee.method1();

        e1.method();
        // e1.method(1); // this will give error because since referencing variable is of Employee class hence it will call its method and not that overloaded method
        ea1.method();
        ea1.method(1);
        A.method1();

        e2.method();
        eb2.method();


        // Both A and B have extended Employee class. But A's method overloaded and B's method override
        // So difference which is coming up is that if we have Employee e1 = new A(), then e1 doesn't have access to A's method i.e.
        // e1.method() will call Employee's method and not the overloaded method present in A.
        // while if we have Employee e2 = new B() then e2 will access B's method only and won't be able to access Employee's method

        System.out.println("\nEnd\n");








        Employee emp = new Employee();
        emp.method(); // Employee

        Employee.method1(); // Employee1
        A.method1(); // Class A

        A a = new A();
        a.method(); // Employee
        a.method(6); // 6

        B b1 = new B();
        Employee employee = new B();

        System.out.println("\nChecking --");
        b1.method(); // Class B
        employee.method(); //Class B

        B.method1(); // Employee 1
    }
}

/*
// Error
class first extends second {}
class second extends first {}
*/
