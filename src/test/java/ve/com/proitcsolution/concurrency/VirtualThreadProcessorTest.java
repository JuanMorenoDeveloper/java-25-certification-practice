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
}
