package threadPractice;

import java.util.Comparator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class EvenAndOffUsingSTreams {

    public static void main(String[] args) {


        ExecutorService executorService = Executors.newFixedThreadPool(2);
        IntStream.rangeClosed(1, 100)
                .forEach(num -> {
                    CompletableFuture<Void> voidCompletableFuture = CompletableFuture.completedFuture(num)
                            .thenAcceptAsync(x -> {
                                if (x % 2 == 0) {
                                    System.out.println(Thread.currentThread().getName() + "--" + x);
                                }
                            }, executorService);

                    voidCompletableFuture.join();

                    CompletableFuture<Void> oldCompletableFuture = CompletableFuture.completedFuture(num)
                            .thenAcceptAsync(x -> {
                                if (x % 2 != 0) {
                                    System.out.println(Thread.currentThread().getName() + "--" + x);
                                }
                            }, executorService);

                    oldCompletableFuture.join();


                });

        executorService.shutdown();
    }
}
