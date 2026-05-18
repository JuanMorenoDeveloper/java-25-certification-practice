package ve.com.proitcsolution.examstyle;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TrickyConceptsProcessorTest {

    @Test
    void testUnnamedVariableExceptionCatch() {
        TrickyConceptsProcessor processor = new TrickyConceptsProcessor();
        assertThat(processor.parseAndSum("10", "20")).isEqualTo(30);
        assertThat(processor.parseAndSum("10", "abc")).isEqualTo(-1);
    }

    @Test
    void testInterfaceConflictResolution() {
        TrickyConceptsProcessor.ConflictResolver resolver = new TrickyConceptsProcessor.ConflictResolver();
        assertThat(resolver.greet()).isEqualTo("Hello from B");
    }

    @Test
    void testImmutableCollectionModification() {
        TrickyConceptsProcessor processor = new TrickyConceptsProcessor();
        List<String> list = List.of("A", "B"); // Immutable list
        assertThatThrownBy(() -> processor.addElementToUnmodifiable(list, "C"))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void testStreamReuseException() {
        TrickyConceptsProcessor processor = new TrickyConceptsProcessor();
        Stream<Integer> stream = Stream.of(1, 2, 3);
        assertThat(processor.countAndMax(stream)).isEqualTo(-1L);
    }

    @Test
    void testStringInterning() {
        TrickyConceptsProcessor processor = new TrickyConceptsProcessor();
        String literal = "Java25";
        String constructed = new String("Java25");
        
        assertThat(processor.isSameReference(literal, "Java25")).isTrue();
        assertThat(processor.isSameReference(literal, constructed)).isFalse();
        assertThat(processor.isSameReference(literal, constructed.intern())).isTrue();
    }

    @Test
    void testLambdaEffectivelyFinal() {
        TrickyConceptsProcessor processor = new TrickyConceptsProcessor();
        assertThat(processor.calculateWithEffectivelyFinal()).isEqualTo(10);
    }
}
