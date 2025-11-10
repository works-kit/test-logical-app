package com.multibahana.testlogical;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.stream.IntStream;

@SpringBootTest
@Slf4j
public class ReverseStringOneTest {

    private static String[] inputTexts;
    private static String[] expectedTexts;

    private static String reverseForLoop(String s) {
        StringBuilder result = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            result.append(s.charAt(i));
        }
        return result.toString();
    }

    private static String reverseWhile(String s) {
        StringBuilder result = new StringBuilder();

        int i = s.length() - 1;
        while (i >= 0) {
            result.append(s.charAt(i));
            i--;
        }
        return result.toString();
    }

    private static String reverseSimple(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    @BeforeEach
    void setUp() {
        inputTexts = new String[]{"halo", "test string", "", "a", "12345", "hello!", "space ", "abcdefghij", "katak"};
        expectedTexts = new String[]{"olah", "gnirts tset", "", "a", "54321", "!olleh", " ecaps", "jihgfedcba", "katak"};
    }

    @Test
    void testReverseSimple() {
        IntStream.range(0, inputTexts.length).forEach(i -> {
            String expected = expectedTexts[i];
            String actual = reverseSimple(inputTexts[i]);
            log.info("{} : {}", expected, actual);
            Assertions.assertEquals(expected, actual);
        });
    }

    @Test
    void testReverseForLoop() {
        IntStream.range(0, inputTexts.length).forEach(i -> {
            String expected = expectedTexts[i];
            String actual = reverseForLoop(inputTexts[i]);
            log.info("{} : {}", expected, actual);
            Assertions.assertEquals(expected, actual);
        });
    }

    @Test
    void testReverseWhile() {
        IntStream.range(0, inputTexts.length).forEach(i -> {
            String expected = expectedTexts[i];
            String actual = reverseWhile(inputTexts[i]);
            log.info("{} : {}", expected, actual);
            Assertions.assertEquals(expected, actual);
        });
    }
}