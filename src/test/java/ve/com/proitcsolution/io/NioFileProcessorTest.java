package ve.com.proitcsolution.io;

import org.junit.jupiter.api.Test;
import com.google.common.jimfs.Configuration;
import com.google.common.jimfs.Jimfs;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class NioFileProcessorTest {
    @Test
    void testReadContent() throws Exception {
        NioFileProcessor processor = new NioFileProcessor();
        try (FileSystem fs = Jimfs.newFileSystem(Configuration.unix())) {
            Path path = fs.getPath("/test.txt");
            Files.writeString(path, "Java 25 IO");
            
            String content = processor.readContent(path);
            assertThat(content).isEqualTo("Java 25 IO");
        }
    }

    @Test
    void testFindJavaFiles() throws Exception {
        NioFileProcessor processor = new NioFileProcessor();
        try (FileSystem fs = Jimfs.newFileSystem(Configuration.unix())) {
            Path dir = fs.getPath("/src");
            Files.createDirectories(dir);
            Files.writeString(dir.resolve("A.java"), "");
            Files.writeString(dir.resolve("B.txt"), "");
            Files.writeString(dir.resolve("C.java"), "");

            List<Path> files = processor.findJavaFiles(dir);
            assertThat(files).hasSize(2)
                    .anyMatch(p -> p.getFileName().toString().equals("A.java"))
                    .anyMatch(p -> p.getFileName().toString().equals("C.java"));
        }
    }

    @Test
    void testSerializeAndDeserialize() {
        NioFileProcessor processor = new NioFileProcessor();
        record SerializableRecord(int id) implements java.io.Serializable {}
        
        SerializableRecord original = new SerializableRecord(42);
        Object deserialized = processor.serializeAndDeserialize(original);
        
        assertThat(deserialized).isInstanceOf(SerializableRecord.class);
        assertThat(((SerializableRecord) deserialized).id()).isEqualTo(42);
    }
}
