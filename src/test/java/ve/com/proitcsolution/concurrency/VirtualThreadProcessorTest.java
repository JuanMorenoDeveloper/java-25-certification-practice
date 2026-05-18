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
    void testProcessWithStructuredConcurrency() throws Exception {
        VirtualThreadProcessor processor = new VirtualThreadProcessor();
        String result = processor.processWithStructuredConcurrency();
        // Assume the implementation runs two tasks that return "Task1" and "Task2" and joins them.
        assertThat(result).contains("Task1", "Task2");
    }

    @Test
    void testProcessWithScopedValue() {
        VirtualThreadProcessor processor = new VirtualThreadProcessor();
        String result = processor.processWithScopedValue();
        assertThat(result).isEqualTo("ScopedContextValue");
    }
}
