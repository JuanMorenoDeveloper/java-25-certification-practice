package ve.com.proitcsolution.concurrency;

import org.junit.jupiter.api.Test;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

class VirtualThreadProcessorTest {
    @Test
    void testCreateVirtualThreadExecutor() {
        VirtualThreadProcessor processor = new VirtualThreadProcessor();
        try (ExecutorService executor = processor.createVirtualThreadExecutor()) {
            AtomicBoolean executed = new AtomicBoolean(false);
            AtomicBoolean isVirtual = new AtomicBoolean(false);
            
            executor.submit(() -> {
                isVirtual.set(Thread.currentThread().isVirtual());
                executed.set(true);
            });
            
            await().untilTrue(executed);
            assertThat(isVirtual.get()).isTrue();
        }
    }

    @Test
    void testProcessWithFutureEnhancements() throws Exception {
        VirtualThreadProcessor processor = new VirtualThreadProcessor();
        try (ExecutorService executor = processor.createVirtualThreadExecutor()) {
            String result = processor.processWithFutureEnhancements(executor);
            assertThat(result).isEqualTo("FutureResult");
        }
    }

    @Test
    void testProcessWithCompletableFuture() throws Exception {
        VirtualThreadProcessor processor = new VirtualThreadProcessor();
        java.util.concurrent.CompletableFuture<String> future = processor.processWithCompletableFuture();
        assertThat(future.get()).isEqualTo("Task1 Task2");
    }
}
