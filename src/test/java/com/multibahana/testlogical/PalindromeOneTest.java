package com.multibahana.testlogical;

import com.multibahana.testlogical.entity.PalindromeCase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.stream.IntStream;

import static com.multibahana.testlogical.entity.PalindromeCase.TEST_CASES;

@SpringBootTest
public class PalindromeOneTest {

    private boolean isPalindromeReverse(String s) {
        return new StringBuilder(s).reverse().toString().equalsIgnoreCase(s);
    }

    private boolean isPalindromeRecursive1(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return isPalindromeRecursive1(s, left + 1, right - 1);

    }

    private boolean isPalindromeRecursive(String text, int left, int right) {
        System.out.println(text + " " + left + " " + right);
        if (left >= right) return true;
        if (text.charAt(left) != text.charAt(right)) return false;
        return isPalindromeRecursive(text, left + 1, right - 1);
    }


    private boolean isPalindromeForLoop(String text) {
        if (text == null) return false;

        String normalized = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String[] normalizedSplit = normalized.split("");
        String[] reversedTexts = new String[normalizedSplit.length];

        int j = 0;
        for (int i = normalizedSplit.length - 1; i >= 0; i--) {
            reversedTexts[j] = normalizedSplit[i];
            j++;
        }

        for (int i = 0; i < normalizedSplit.length; i++) {
            if (!reversedTexts[i].equalsIgnoreCase(normalizedSplit[i])) {
                return false;
            }
        }

        return true;
    }

    private boolean isPalindromeWhile(String text) {
        if (text == null) return false;

        String normalized = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String[] normalizedSplit = normalized.split("");
        String[] reversedTexts = new String[normalizedSplit.length];

        int i = normalizedSplit.length - 1;
        int j = 0;
        while (i >= 0) {
            reversedTexts[j] = normalizedSplit[i];
            i--;
            j++;
        }

        int ii = 0;
        while (ii < normalizedSplit.length) {
            if (!reversedTexts[ii].equalsIgnoreCase(normalizedSplit[ii])) {
                return false;
            }
            ii++;
        }

        return true;
    }

    private boolean isPalindromeWhileWithChartAt(String text) {
        if (text == null) return false;

        String normalized = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    private boolean isPalindromeSimple(String text) {
        if (text == null) return false;
        String normalized = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int normalizedLength = normalized.length();

        return IntStream.range(0, normalizedLength / 2).allMatch(item -> normalized.charAt(item) == normalized.charAt(normalizedLength - item - 1));
    }


    @Test
    void testAllPalindromeReverse() {
        for (PalindromeCase c : TEST_CASES) {
            String normalized = c.input().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

            boolean result = isPalindromeReverse(normalized);
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromeRecursive() {
        for (PalindromeCase c : TEST_CASES) {
            String normalized = c.input().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

            boolean result = isPalindromeRecursive(normalized, 0, normalized.length() - 1);
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromeRecursive1() {
        for (PalindromeCase c : TEST_CASES) {
            String normalized = c.input().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

            boolean result = isPalindromeRecursive1(normalized, 0, normalized.length() - 1);
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromesForLoop() {
        for (PalindromeCase c : TEST_CASES) {
            boolean result = isPalindromeForLoop(c.input());
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromesWhile() {
        for (PalindromeCase c : TEST_CASES) {
            boolean result = isPalindromeWhile(c.input());
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromesWhileWithCharAt() {
        for (PalindromeCase c : TEST_CASES) {
            boolean result = isPalindromeWhileWithChartAt(c.input());
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }

    @Test
    void testAllPalindromesSimple() {
        for (PalindromeCase c : TEST_CASES) {
            boolean result = isPalindromeSimple(c.input());
            Assertions.assertEquals(c.expected(), result, "Gagal untuk input: " + c.input());
        }
    }
}
