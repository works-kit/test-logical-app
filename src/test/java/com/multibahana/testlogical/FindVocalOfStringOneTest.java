package com.multibahana.testlogical;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;
import lombok.extern.slf4j.Slf4j;

import java.util.stream.Stream;

@Slf4j
@SpringBootTest
public class FindVocalOfStringOneTest {

    private static long findVocalForLoop(String s) {
        if (s == null || s.isBlank()) return 0;
        String pattern = "aiueo";
        String normalized = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String[] normalizedSplit = normalized.split("");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < normalizedSplit.length; i++) {
            if (pattern.contains(normalizedSplit[i])) {
                result.append(normalizedSplit[i]);
            }
        }
        return result.toString().length();
    }

    private static long findVocalForLoopIndexOf(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        String normalized = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        final String VOWELS = "aiueo";
        long vocalCount = 0;
        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            if (VOWELS.indexOf(c) != -1) {
                vocalCount++;
            }
        }
        return vocalCount;
    }

    private static long findVocalStream(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        String normalized = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        return normalized.chars().filter(i -> "aiueo".indexOf(i) != -1).count();
    }

    private static Stream<Arguments> vocalTestData() {
        return Stream.of(
                Arguments.of(null, 0L),
                Arguments.of("", 0L),
                Arguments.of("     ", 0L),
                Arguments.of("a", 1L),
                Arguments.of("b", 0L),
                Arguments.of("AiUeO", 5L),
                Arguments.of("Halo Udin!", 4L),
                Arguments.of("aaaiiuueeoo", 11L),
                Arguments.of("123%&$#", 0L),
                Arguments.of("R1ver Flow", 2L),
                Arguments.of("Programming", 3L)
        );
    }

    @BeforeEach
    void setUp() {
    }

    @ParameterizedTest()
    @MethodSource("vocalTestData")
    void testFindVocalForLoop(String input, long expected) {
        long actual = findVocalForLoop(input);
        Assertions.assertEquals(expected, actual,
                "findVocalForLoop gagal pada input: " + input);
    }

    @ParameterizedTest()
    @MethodSource("vocalTestData")
    void testFindVocalForLoopIndexOf(String input, long expected) {
        long actual = findVocalForLoopIndexOf(input);
        Assertions.assertEquals(expected, actual,
                "findVocalForLoopIndexOf gagal pada input: " + input);
    }

    @ParameterizedTest(name = "Stream - Input: \"{0}\" -> Expected: {1}")
    @MethodSource("vocalTestData")
    void testFindVocalStream(String input, long expected) {
        long actual = findVocalStream(input);
        Assertions.assertEquals(expected, actual,
                "findVocalStream gagal pada input: " + input);
    }
}