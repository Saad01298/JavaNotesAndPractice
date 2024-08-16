package Asynchronous;

import java.util.concurrent.*;

public class FutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {


        System.out.println("By");

        ExecutorService es = Executors.newFixedThreadPool(5);
        Future<Integer> submit = es.submit(() -> {
            Thread.sleep(999999);
            return 0;
        });

        Integer i;
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
             i = submit.get(5,timeUnit);
        } catch (TimeoutException e) {
            i = 9;
            System.out.println(e.getMessage());
        }

        System.out.println("i value => "+i);

        System.out.println("\n\n\n\n\nHello");

        System.out.println("Before Loop");
        long startTime = System.currentTimeMillis();
        while (true) {
            long currTime = System.currentTimeMillis();
            if (currTime - startTime > 500) {
                break;
            }
        }
        System.out.println("After Loop");

        ExecutorService executorService = Executors.newFixedThreadPool(9);

        System.out.println("Before 1st initialization");

        Future<Integer> inside_es = null;

        inside_es = executorService.submit(() -> {
            System.out.println("Start ES 1 "+Thread.currentThread().getId());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
            return 2;
        });

        System.out.println("After 1st initialization");

        inside_es = executorService.submit(()->{
            System.out.println("Start ES 2 "+Thread.currentThread().getId());
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            return 3;
        });


//        System.out.println("Main: "+Thread.currentThread().getId());

        Integer integer = inside_es.get();

        inside_es = executorService.submit(()->{
            System.out.println("Start ES 3 "+Thread.currentThread().getId());
            try {
                Thread.sleep(3000);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            return 5;
        });

        System.out.println("After get 1");
        System.out.println("Main 2: "+Thread.currentThread().getId());
        System.out.println("Before get 2");


        System.out.println(integer);

        integer = inside_es.get();

        System.out.println("Future Completed");

        System.out.println(integer);

    }
}
