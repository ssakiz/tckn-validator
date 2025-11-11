package com.example.util;

/**
 * Utility class for TCKN (Turkish Identification Number) checksum calculations.
 * 
 * Provides a canonical implementation of the TCKN checksum algorithm
 * to be used across the application.
 */
public class TcknChecksumUtil {

    private TcknChecksumUtil() {
        // Utility class - prevent instantiation
    }

    /**
     * Calculates the expected check digit for a TCKN based on its first 10 digits.
     * 
     * Algorithm: multiply each of the first 10 digits by alternating weights (2 and 1)
     * - Position 0, 2, 4, 6, 8 → multiply by 2
     * - Position 1, 3, 5, 7, 9 → multiply by 1
     * 
     * @param digits array of 11 integer digits representing the TCKN
     * @return the calculated check digit (0-9)
     * @throws IllegalArgumentException if digits array is not exactly 11 elements
     * @throws IllegalArgumentException if any element is not a valid digit (0-9)
     */
    public static int calculateCheckDigit(int[] digits) {
        if (digits == null || digits.length != 11) {
            throw new IllegalArgumentException("Digits array must be exactly 11 elements");
        }

        // Validate all elements are valid digits
        for (int i = 0; i < 11; i++) {
            if (digits[i] < 0 || digits[i] > 9) {
                throw new IllegalArgumentException(
                        "All elements must be valid digits (0-9), but element at index " + i + 
                        " is " + digits[i]);
            }
        }

        // Calculate sum of first 10 digits with alternating weights
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += digits[i] * (i % 2 == 0 ? 2 : 1);
        }

        // Calculate the check digit
        int remainder = sum % 10;
        return remainder == 0 ? 0 : 10 - remainder;
    }

    /**
     * Validates the checksum of a TCKN digit array.
     * 
     * @param digits array of 11 integer digits representing the TCKN
     * @return true if the last digit matches the calculated check digit, false otherwise
     * @throws IllegalArgumentException if digits array is not exactly 11 elements or contains invalid values
     */
    public static boolean isChecksumValid(int[] digits) {
        int expectedCheckDigit = calculateCheckDigit(digits);
        return digits[10] == expectedCheckDigit;
    }
}
