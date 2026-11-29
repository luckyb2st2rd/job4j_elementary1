package ru.job4j.loop;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class CounterTest {

    @Test
    void whenStart0Finish5Then15() {
        int input = 0;
        int finish = 5;
        int expected = 15;
        int output = Counter.sum(input, finish);
        assertThat(output).isEqualTo(expected);
    }

    @Test
    void whenStart5Finish0Then0() {
        int input = 5;
        int finish = 0;
        int expected = 0;
        int output = Counter.sum(input, finish);
        assertThat(output).isEqualTo(expected);
    }
}