package ve.com.proitcsolution.exceptions;

public class ExceptionProcessor {
    public void processWithMultiCatch() throws Exception {
        // Implement multi-catch block here
    }

    public void processWithTryWithResourcesAndSuppressed() throws Exception {
        // Use a dummy AutoCloseable that throws an exception on close
        // and throw another exception inside the try block to see suppression
    }
}
