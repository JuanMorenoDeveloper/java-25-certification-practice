package ve.com.proitcsolution.modules;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ModuleProcessorTest {
    @Test
    void testGetModuleName() {
        ModuleProcessor processor = new ModuleProcessor();
        // Since we aren't compiling this as a true named module in test yet, 
        // we can just check it returns something we expect.
        assertThat(processor.getModuleName()).isEqualTo("ve.com.proitcsolution.modules");
    }
}
