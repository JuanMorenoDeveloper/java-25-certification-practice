package ve.com.proitcsolution.io;

import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;

public class NioFileProcessor {
    public String readContent(Path filePath) {
        try {
            return Files.readString(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
