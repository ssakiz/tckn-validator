package com.example;

import com.example.util.TcknChecksumUtil;

/**
 * Validates Turkish Identification Numbers (TCKN) with comprehensive validation.
 * 
 * A TCKN is an 11-digit number with specific validation rules:
 * - Must be exactly 11 digits
 * - Cannot start with 0
 * - All characters must be digits
 * - Must pass the official checksum validation
 */
public class TcknValidator {

    /**
     * Enum representing the validation result and failure reasons for TCKN validation.
     * Provides clear, descriptive feedback about why a validation failed.
     */
    public enum TcknValidationResult {
        VALID("The TCKN is valid."),
        NULL_OR_EMPTY("TCKN cannot be null or empty."),
        INVALID_LENGTH("TCKN must be exactly 11 characters long."),
        INVALID_CHARACTERS("TCKN must contain only digits."),
        LEADING_ZERO("TCKN cannot start with zero (01 is not a valid ID)."),
        INVALID_CHECKSUM("The checksum validation failed.");

        private final String message;

        TcknValidationResult(String message) {
            this.message = message;
        }

        /**
         * Returns whether this result represents a valid TCKN.
         */
        public boolean isValid() {
            return this == VALID;
        }

        /**
         * Returns the descriptive message for this validation result.
         */
        public String getMessage() {
            return message;
        }
    }

    /**
     * Validates a Turkish Identification Number (TCKN) using the checksum algorithm.
     * 
     * The validation process:
     * 1. Checks if the input is null or empty
     * 2. Validates the length is exactly 11 characters
     * 3. Verifies all characters are digits
     * 4. Rejects numbers starting with 0 (invalid IDs must not start with 0)
     * 5. Calculates and verifies the checksum using the official TCKN algorithm
     *
     * @param tckn The TCKN string to validate
     * @return TcknValidationResult enum indicating validity and reason for failure if invalid
     */
    public static TcknValidationResult isValidTckn(String tckn) {
        // Validation 1: Check if the TCKN is null or empty
        if (tckn == null || tckn.isEmpty()) {
            return TcknValidationResult.NULL_OR_EMPTY;
        }

        // Validation 2: Check if the TCKN length is exactly 11 digits
        if (tckn.length() != 11) {
            return TcknValidationResult.INVALID_LENGTH;
        }

        // Validation 3: Check if all characters in the TCKN are digits
        for (char c : tckn.toCharArray()) {
            if (!Character.isDigit(c)) {
                return TcknValidationResult.INVALID_CHARACTERS;
            }
        }

        // Validation 4: Reject numbers with leading zero
        // Turkish IDs cannot start with 0 (e.g., 01234567890 is invalid)
        if (tckn.charAt(0) == '0') {
            return TcknValidationResult.LEADING_ZERO;
        }

        // Convert the TCKN string to an array of integers for checksum calculation
        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = tckn.charAt(i) - '0';
        }

        // Validation 5: Validate the checksum using the canonical utility
        if (!TcknChecksumUtil.isChecksumValid(digits)) {
            return TcknValidationResult.INVALID_CHECKSUM;
        }

        return TcknValidationResult.VALID;
    }

    /**
     * Main method demonstrating TCKN validation with various test cases.
     * Shows both valid and invalid TCKNs and their validation results.
     */
    public static void main(String[] args) {
        // Test cases demonstrating different validation scenarios
        String[] testCases = {
            "12345678902",  // Valid TCKN
            "11111111111",  // Invalid checksum
            "12345678901",  // Invalid checksum
            "0234567890A",  // Contains non-digit character
            "01234567890",  // Leading zero (invalid)
            "12345",        // Too short
            "123456789012", // Too long
            null,           // Null input
            ""              // Empty input
        };

        System.out.println("TCKN Validation Results:");
        System.out.println("========================\n");

        for (String testCase : testCases) {
            TcknValidationResult result = isValidTckn(testCase);
            String displayValue = testCase == null ? "null" : (testCase.isEmpty() ? "\"\"" : testCase);
            System.out.printf("Input: %-15s | Result: %-18s | Message: %s%n",
                    displayValue, result, result.getMessage());
        }
    }
}
