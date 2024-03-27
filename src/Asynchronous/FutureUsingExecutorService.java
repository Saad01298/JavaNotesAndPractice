package Asynchronous;

import java.util.List;
import java.util.concurrent.*;

public class FutureUsingExecutorService {

    static void combinedCompletableFuture() {
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Started combined future 1");
            return "Hello";
        });

        System.out.println("Combined after future 1");

        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Started combined future 2");
            return "World";
        });

        System.out.println("Combined after future 2");

        CompletableFuture<String> combinedFuture = future1.thenCombine(future2, (result1, result2) -> result1 + " " + result2);

        combinedFuture.thenAccept(System.out::println);
    }

    static void chainThem() {
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("future 1");
            return "Hello";
        });

        System.out.println("Chain after future 1");

        CompletableFuture<String> future2 = future1.thenCompose(result -> CompletableFuture.supplyAsync(() -> {
            System.out.println("future 2");
            return result + " World";
        }));

        System.out.println("Chain after future 2");

        CompletableFuture<Void> combinedFuture = future2.thenAccept(System.out::println);

        System.out.println("After combined future");

        combinedFuture.join();
        System.out.println("After join");
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureUsingExecutorService.combinedCompletableFuture();
        FutureUsingExecutorService.chainThem();

        // this will create 10 threads and if I use service.submit() multiple times then 10 thread will handle those async
        // tasks but if tasks increased too much then also our count of thread handling them will remain 10 i.e. certain tasks
        // will queue up. And if we had 0 thread instead of 10 then, then it will throw exception
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        CompletableFuture<List<Integer>> completableFuture = CompletableFuture.supplyAsync(() -> {
            // do api call (i.e. async task)
            System.out.println("Thread: " + Thread.currentThread().getName());
            try {
                Thread.sleep(9000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return List.of(1, 2, 3, 4, 6);
        }, executorService);
//
        completableFuture.thenAccept(list -> {
            System.out.println(list);
        });

//        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(()->{
//            System.out.println("I am supplyAsync");
//            return "Saad";
//        });

//        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(()->{
//            System.out.println("I am in thread");
//        });
//
//        completableFuture.get(); // If its not written then "I am in thread" will not print

        System.out.println("I am at end");

//        completableFuture.get(); // this will not print again


    }
}
