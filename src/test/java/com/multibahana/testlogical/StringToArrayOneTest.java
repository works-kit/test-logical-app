package com.multibahana.testlogical;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootTest
@Slf4j
public class StringToArrayOneTest {

    private static char[] stringToArrayForloop(String s) {
        if (s == null || s.isBlank()) return new char[0];

        String normalized = s.replaceAll("\\s+", "");

        final char[] chars = new char[normalized.length()];

        for (int i = 0; i < normalized.length(); i++) {
            chars[i] = normalized.charAt(i);
        }
        return chars;
    }

    private static char[] stringToArrayBuiltIn(String s) {
        return s.toCharArray();
    }

    private static char[] stringToArrayStream(String s) {
        String normalized = s.replaceAll("\\s+", "");
        return normalized.chars()
                .mapToObj(item -> (char) item)
                .map(Objects::toString)
                .collect(Collectors.joining())
                .toCharArray();
    }

    private static Stream<Arguments> testCase() {
        return Stream.of(
                Arguments.of("", "[]"),
                Arguments.of("   ", "[]"),
                Arguments.of("  a  b c", "[a, b, c]"),
                Arguments.of("  a  b c", "[a, b, c]"),
                Arguments.of("a", "[a]"),
                Arguments.of("abc", "[a, b, c]"),
                Arguments.of("a1b2c3", "[a, 1, b, 2, c, 3]"),
                Arguments.of("a1!b2@c#", "a1!b2@c#".toCharArray())
        );
    }

    @BeforeEach
    void setUp() {

    }

    @ParameterizedTest
    @MethodSource("testCase")
    void testStringToArrayForLoop(String input, String expected) {
        List.of("", "  ", " a b   c", "a", "abc", "a1b2c3", "a1!b2@c#")
                .forEach(item -> {
                    log.info(Arrays.toString(stringToArrayForloop(item)));
                });
    }

}
