package ve.com.proitcsolution.io;

import org.junit.jupiter.api.Test;
import com.google.common.jimfs.Configuration;
import com.google.common.jimfs.Jimfs;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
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
}
