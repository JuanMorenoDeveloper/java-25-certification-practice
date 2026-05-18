package ve.com.proitcsolution.io;

import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

public class NioFileProcessor {
    /**
     * Exam Topic: I/O (NIO.2)
     * Task: Read and return the entire content of the given file path.
     */
    public String readContent(Path filePath) {
        try {
            return Files.readString(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Exam Topic: I/O (NIO.2 path traversal)
     * Task: Use Files.walk or Files.find to locate all java files under the directory.
     */
    public List<Path> findJavaFiles(Path dir) {
        try (Stream<Path> stream = Files.find(dir, Integer.MAX_VALUE, 
                (path, attrs) -> path.toString().endsWith(".java"))) {
            return stream.toList();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Exam Topic: I/O (Serialization)
     * Task: Serialize and then deserialize the given object using ObjectOutputStream and ObjectInputStream.
     */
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
