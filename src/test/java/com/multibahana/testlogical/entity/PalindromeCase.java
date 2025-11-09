package com.multibahana.testlogical.entity;

import java.util.List;

public record PalindromeCase(String input, boolean expected) {
    public static List<PalindromeCase> TEST_CASES = List.of(
            new PalindromeCase("katak", true),
            new PalindromeCase("kataka", false),
            new PalindromeCase("RaceCar", true),
            new PalindromeCase("Level", true),
            new PalindromeCase("KAYAK", true),
            new PalindromeCase("kasur rusak", true),
            new PalindromeCase("step on no pets", true),
            new PalindromeCase("step on no dogs", false),
            new PalindromeCase("A man, a plan, a canal, Panama", true),
            new PalindromeCase("Hello, World!", false),
            new PalindromeCase("", true),
            new PalindromeCase("a", true),
            new PalindromeCase("12321", true),
            new PalindromeCase("12345", false),
            new PalindromeCase("1A2B2a1", true),
            new PalindromeCase("12AB21", false));
}
