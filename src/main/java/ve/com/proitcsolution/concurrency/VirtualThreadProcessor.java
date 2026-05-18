package ve.com.proitcsolution.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadProcessor {
    public ExecutorService createVirtualThreadExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    public String processWithStructuredConcurrency() throws Exception {
        return null; // use StructuredTaskScope.ShutdownOnFailure
    }

    public String processWithScopedValue() {
        return null; // use ScopedValue.where(...).call(...)
    }
}
