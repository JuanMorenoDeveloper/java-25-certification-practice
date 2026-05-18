package ve.com.proitcsolution.concurrency;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadProcessor {
    public ExecutorService createVirtualThreadExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    public String processWithFutureEnhancements(ExecutorService executor) throws Exception {
        Future<String> future = executor.submit(() -> "FutureResult");
        // Wait for completion
        while (future.state() != Future.State.SUCCESS) {
            Thread.sleep(10);
        }
        return future.resultNow();
    }

    public CompletableFuture<String> processWithCompletableFuture() {
        return CompletableFuture.supplyAsync(() -> "Task1")
                .thenApply(s -> s + " Task2");
    }
}
