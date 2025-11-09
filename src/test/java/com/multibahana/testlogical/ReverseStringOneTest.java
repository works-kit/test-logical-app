package com.multibahana.testlogical;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.stream.IntStream;

@SpringBootTest
@Slf4j
public class ReverseStringOneTest {

    private static String[] list;

    private static String reverseForLoop(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        return result;
    }

    @BeforeEach
    void setUp() {
        list = new String[]{"halo",
                "test string",
                "",
                "a",
                "12345",
                "hello!",
                "space ",
                "abcdefghij",
                "katak"
        };
    }

    @Test
    void testReverseForLoop() {
        String[] expectedOutputs = new String[]{
                "olah",
                "gnirts tset",
                "",
                "a",
                "54321",
                "!olleh",
                " ecaps",
                "jihgfedcba",
                "katak"
        };

        IntStream.range(0, list.length)
                .forEach(i ->{
                    String expected = expectedOutputs[i];
                    String actual = reverseForLoop(list[i]);
                    log.info("{} : {}", expected, actual);
                    Assertions.assertEquals(expected,actual);
                });
    }
}
