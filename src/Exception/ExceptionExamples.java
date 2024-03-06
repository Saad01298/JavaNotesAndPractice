package Exception;

public class ExceptionExamples {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;
        int c;

        try {
            c = a/b;
        } catch (Exception e) {
            System.out.println("Exception = "+e);
//            System.exit(a);
        }

        System.out.println("Reached, although exception occurred!");
    }
}
