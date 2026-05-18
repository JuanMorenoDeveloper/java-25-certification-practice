package ve.com.proitcsolution.io;

import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

public class NioFileProcessor {
    public String readContent(Path filePath) {
        try {
            return Files.readString(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Path> findJavaFiles(Path dir) {
        try (Stream<Path> stream = Files.find(dir, Integer.MAX_VALUE, 
                (path, attrs) -> path.toString().endsWith(".java"))) {
            return stream.toList();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Object serializeAndDeserialize(Object obj) {
        try {
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(bos);
            oos.writeObject(obj);
            
            java.io.ByteArrayInputStream bis = new java.io.ByteArrayInputStream(bos.toByteArray());
            java.io.ObjectInputStream ois = new java.io.ObjectInputStream(bis);
            return ois.readObject();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
