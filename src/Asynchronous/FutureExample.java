package Asynchronous;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        System.out.println("Before Future");

        Future<Integer> future = executorService.submit(()->{ // If using .execute(), then remember that Runnable cannot throw checked exceptions.

            System.out.println("Thread: " + Thread.currentThread().getName());
            System.out.println("Inside Future");
            try {
                Thread.sleep(3000);
                System.out.println("After Sleep");
                return 2;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println("After Future");

        System.out.println("Thread: " + Thread.currentThread().getName());

        Integer integer = future.get();
        System.out.println(integer);

        System.out.println("End Future");

        System.out.println("Thread: " + Thread.currentThread().getName());

        System.out.println("Before Loop");
        long startTime = System.currentTimeMillis();
        while (true) {
            long currTime = System.currentTimeMillis();
            if (currTime - startTime > 2000) {
                break;
            }
        }
        System.out.println("After Loop");

    }
}
