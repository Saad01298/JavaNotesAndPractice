package TryCatchFinally;

public class TryCatch {
    public static void main(String[] args) throws Exception{

        int a = 7;
        int b = 0;
        int c;

        // c = a/b; // Uncomment it and see that if main throw an error and we don't handle it then it will end program

        // throw new RuntimeException();

        try{
            c = a/b;
          // throw new RuntimeException();
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Execution continue even after catch!");


        // catch not mandatory
        try{
            c=a/b;
        }
        finally{System.out.println("Still running");}

        // finally not written still no error
        try{}
        catch(Exception e){}

        // try is mandatory
//        catch(){}
//        finally {}

        // either catch or finally is required
//        try{}
    }
}
