package ve.com.proitcsolution.concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadProcessor {
    /**
     * Exam Topic: Concurrency (Virtual Threads)
     * Task: Return an ExecutorService configured to start a new virtual thread per task.
     */
    public ExecutorService createVirtualThreadExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    /**
     * Exam Topic: Concurrency (Future Enhancements)
     * Task: Submit a task returning "FutureResult" to the executor.
     * Wait for it to complete using its state, then return the result using resultNow().
     */
    public String processWithFutureEnhancements(ExecutorService executor) throws Exception {
        Future<String> future = executor.submit(() -> "FutureResult");
        // Wait for completion
        while (future.state() != Future.State.SUCCESS) {
            Thread.sleep(10);
        }
        return future.resultNow();
    }

    /**
     * Exam Topic: Concurrency (CompletableFuture)
     * Task: Return a CompletableFuture that supplies "Task1" asynchronously,
     * then appends " Task2" to the result.
     */
    public CompletableFuture<String> processWithCompletableFuture() {
        return CompletableFuture.supplyAsync(() -> "Task1")
            .thenApply(s -> s + " Task2");
    }
}
