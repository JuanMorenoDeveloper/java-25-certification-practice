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
