package ThreadExamples;

import java.util.concurrent.atomic.AtomicInteger;

class ThreadExample extends Thread {
    @Override
    public void run () {
        try {
            System.out.println(
                    "Thread " + Thread.currentThread().getId() + " is running"
            );
        } catch (Exception e) {
            System.out.print("Exception!");
        }
    }
}

class sdf {
    sdf() {
        System.out.println("SDF");
    }
}

class Object {
    sdf d = new sdf();
    Object() {

    }
}

public class ThreadClassExample {
    public static void main(String[] args) {
        Object obj = new Object();




//        for (int i = 1; i <= 10; i++) {
//            System.out.println("i is => "+i);
//        }

//        for (int i = 1; i <= 10; i++) {
//            int j = i;
//            Thread sampleThread = new Thread(()->{
//                System.out.println(j);
//            });
//        }




//        for (int i = 0; i < 5; i++) {
//            ThreadExample threadExample = new ThreadExample();
//            threadExample.start();
//        }

        // Using Lambda Expression
//        Thread myThread = new Thread(() -> {
//            // Code to be executed by the thread
//            for (int i = 0; i < 10; i++) {
//                System.out.println("Thread: " + Thread.currentThread().getId() + ", Count: " + i);
//            }
//        });
//
//        // Start the thread
//        myThread.start();

//        for (int i = 0; i < 20; i++) {
//            int finali = i;
//            Thread lambdaThread = new Thread(()->{
//                try {
//                    System.out.println(
//                            finali + " Thread " + Thread.currentThread().getId() + " is running"
//                    );
//                } catch (Exception e) {
//                    System.out.print("Exception!");
//                }
//            });
//            lambdaThread.start();
//        }
    }
}
