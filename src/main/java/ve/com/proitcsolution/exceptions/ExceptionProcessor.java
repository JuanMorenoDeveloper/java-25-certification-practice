package ve.com.proitcsolution.exceptions;

public class ExceptionProcessor {
    /**
     * Exam Topic: Exceptions (Multi-catch)
     * Task: Implement a multi-catch block catching both IOException and SQLException.
     */
    public void processWithMultiCatch() throws Exception {
        try {
            if (Math.random() > 0.5) throw new java.io.IOException();
            else throw new java.sql.SQLException();
        } catch (java.io.IOException | java.sql.SQLException e) {
            // handled
        }
    }

    /**
     * Exam Topic: Exceptions (Try-With-Resources & Suppressed Exceptions)
     * Task: Create a dummy AutoCloseable that throws an exception in close().
     * Throw a RuntimeException in the try block to see the close exception suppressed.
     */
    public void processWithTryWithResourcesAndSuppressed() throws Exception {
        class FailingResource implements AutoCloseable {
            public void close() throws Exception {
                throw new IllegalStateException("Close exception");
            }
        }
        
        try (FailingResource r = new FailingResource()) {
            throw new RuntimeException("Main exception");
        }
    }
}
