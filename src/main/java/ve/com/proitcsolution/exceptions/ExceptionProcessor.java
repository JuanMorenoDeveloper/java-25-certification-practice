package ve.com.proitcsolution.exceptions;

public class ExceptionProcessor {
    /**
     * Exam Topic: Exceptions (Multi-catch)
     * Task: Implement a multi-catch block catching both IOException and SQLException.
     */
    public void processWithMultiCatch() throws Exception {
        // Implement multi-catch block here
    }

    /**
     * Exam Topic: Exceptions (Try-With-Resources & Suppressed Exceptions)
     * Task: Create a dummy AutoCloseable that throws an exception in close().
     * Throw a RuntimeException in the try block to see the close exception suppressed.
     */
    public void processWithTryWithResourcesAndSuppressed() throws Exception {
        // Use a dummy AutoCloseable that throws an exception on close
        // and throw another exception inside the try block to see suppression
    }
}
