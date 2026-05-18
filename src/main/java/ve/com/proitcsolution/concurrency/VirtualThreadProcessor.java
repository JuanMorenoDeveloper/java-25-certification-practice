package ve.com.proitcsolution.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadProcessor {
    public ExecutorService createVirtualThreadExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}
