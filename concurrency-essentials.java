import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Topic 14: Concurrency Essentials (ExecutorService, AtomicInteger, ConcurrentHashMap, CompletableFuture).
 */
class ConcurrencyEssentials {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        Map<String, Integer> workerCounts = new ConcurrentHashMap<>();

        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            pool.submit(() -> {
                String threadName = Thread.currentThread().getName();
                int seq = counter.incrementAndGet();
                workerCounts.merge(threadName, 1, Integer::sum);
                System.out.println("Task " + taskId + " executed by " + threadName + " (seq=" + seq + ")");
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Total tasks completed: " + counter.get());
        System.out.println("Tasks per thread     : " + workerCounts);

        // Asynchronous pipeline with CompletableFuture
        CompletableFuture<String> asyncGreeting = CompletableFuture
                .supplyAsync(() -> "Java Concurrency")
                .thenApply(topic -> "Completed module: " + topic);
        System.out.println(asyncGreeting.join());
    }
}
