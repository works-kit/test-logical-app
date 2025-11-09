package com.multibahana.testlogical;

import com.multibahana.testlogical.entity.PalindromeCase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PalindromeTwoTest {

    @Test
    void testPalindromeWhileSimple() {
        PalindromeCase.TEST_CASES.forEach(item -> {
            boolean result = palindromeWhileSimple(item.input());
            Assertions.assertEquals(item.expected(), result, item.input());
        });
    }

    @Test
    void testPalindromeWhile() {
        PalindromeCase.TEST_CASES.forEach(item -> {
            boolean result = palindromeWhile(item.input());
            Assertions.assertEquals(item.expected(), result, item.input());
        });
    }

    @Test
    void testPalindromeForLoop() {
        PalindromeCase.TEST_CASES.forEach(item -> {
            boolean result = palindromeForLoop(item.input());
            Assertions.assertEquals(item.expected(), result, item.input());
        });
    }

    private boolean palindromeWhileSimple(String input) {
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String[] normalizedSplit = normalized.split("");

        int left = 0;
        int right = normalizedSplit.length - 1;
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            right--;
            left++;
        }
        return true;
    }

    private boolean palindromeWhile(String input) {
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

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
            if (!normalizedSplit[ii].equalsIgnoreCase(reversedTexts[ii])) {
                return false;
            }
            ii++;
        }
        return true;
    }

    private boolean palindromeForLoop(String input) {
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String[] normalizedSplit = normalized.split("");
        String[] reversedTexts = new String[normalizedSplit.length];

        int j = 0;
        for (int i = normalizedSplit.length - 1; i >= 0; i--) {
            reversedTexts[j] = normalizedSplit[i];
            j++;
        }

        for (int i = 0; i < normalizedSplit.length; i++) {
            if (!normalizedSplit[i].equalsIgnoreCase(reversedTexts[i])) {
                return false;
            }
        }

        return true;
    }

}
