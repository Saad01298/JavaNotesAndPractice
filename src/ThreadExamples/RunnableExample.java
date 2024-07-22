package ThreadExamples;

class ThreadThroughRunnable implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println(
                    "Thread " + Thread.currentThread().getId() + " is running"
            );
        } catch (Exception e) {
            System.out.print("Exception!");
        }
    }
}

public class RunnableExample {
    public static void main(String[] args) {
//        for (int i = 0; i < 5; i++) {
//            Thread thread = new Thread(new ThreadThroughRunnable());
//            thread.start();
//        }



        // This won't create a new thread
        Runnable r = () -> {
//            System.out.println("Saad Ali");
            System.out.println(
                    "Lambda Thread " + Thread.currentThread().getId() + " is running"
            );
        };
        r.run();

        // For creating a new thread use below code
        for (int i = 0; i < 5; i++) {
            Thread thread = new Thread(r);
            thread.start();
        }
    }
}
