package kz.learning.ledger.kata;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class NumbersTest {
    @Test
    public void maxTest() {
        assertThat(Numbers.max(3, 9, 5)).isEqualTo(9);
        assertThat(Numbers.max(-1, -5, -3)).isEqualTo(-1);
    }
}
