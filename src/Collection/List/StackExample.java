package Collection.List;

import java.util.List;
import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {

        // The Stack class in Java extends the Vector class, which implements the List interface.
        // Vectors internally use array of Object to store data. So in a nutshell Stack class uses
        // Object arrays to store data and not linked lists.


        List stackWithList = new Stack<>();
        stackWithList.add(3);
        stackWithList.add("SDA");
        stackWithList.add(2);
        stackWithList.add("SadgadDA");
        stackWithList.get(0);
        System.out.println(stackWithList.get(0));

        Stack sdf = new Stack<>();
        sdf.add(3);
        sdf.add("SDA");
        sdf.add(2);
        sdf.add("SaxaswdgadDA");
        System.out.println(sdf.get(0));
        System.out.println(sdf.pop());


        Stack stack1 = new Stack();
        Stack<String> stack2 = new Stack<String>();

        // pushing the elements
        stack1.push(4);
        stack1.push(4.4);
        stack1.push("Allp");
        stack1.push("Geeks");

        stack2.push("Geeks");
        stack2.push("4");
        stack2.push("For");
        stack2.push("Geeks");

        // Printing the Stack Elements
        System.out.println(stack1);
        System.out.println(stack2);

        stack1.pop();
        System.out.println(stack1);

        System.out.println("Peek");
        String peek = (String) stack1.peek();
        System.out.println(peek);

        stack1.pop();
        double peek2 = (double) stack1.peek();
        System.out.println(peek2);
    }
}
