package ve.com.proitcsolution.oop;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RecordsTest {
    @Test
    void testCompactConstructorValidation() {
        assertThatThrownBy(() -> new PersonRecord("Alice", -5))
                .isInstanceOf(IllegalArgumentException.class);
        
        PersonRecord p = new PersonRecord("Bob", 30);
        assertThat(p.age()).isEqualTo(30);
    }
}
