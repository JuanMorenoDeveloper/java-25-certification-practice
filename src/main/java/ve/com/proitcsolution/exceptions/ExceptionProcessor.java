package ve.com.proitcsolution.exceptions;

public class ExceptionProcessor {
    public void processWithMultiCatch() throws Exception {
        try {
            if (Math.random() > 0.5) throw new java.io.IOException();
            else throw new java.sql.SQLException();
        } catch (java.io.IOException | java.sql.SQLException e) {
            // handled
        }
    }

    public void processWithTryWithResourcesAndSuppressed() throws Exception {
        // Use a dummy AutoCloseable that throws an exception on close
        // and throw another exception inside the try block to see suppression
    }
}
