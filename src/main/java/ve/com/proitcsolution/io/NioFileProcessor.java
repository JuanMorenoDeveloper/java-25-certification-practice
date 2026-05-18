package ve.com.proitcsolution.io;

import java.nio.file.Path;
<<<<<<< HEAD
import java.nio.file.Files;
import java.io.IOException;
=======
import java.util.List;
>>>>>>> main

public class NioFileProcessor {
    public String readContent(Path filePath) {
        try {
            return Files.readString(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Path> findJavaFiles(Path dir) {
        return null; // use Files.walk or Files.find
    }

    public Object serializeAndDeserialize(Object obj) {
        return null; // use ObjectOutputStream and ObjectInputStream
    }
}
