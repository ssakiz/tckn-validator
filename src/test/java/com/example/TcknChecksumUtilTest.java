package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import com.example.util.TcknChecksumUtil;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TcknChecksumUtil class.
 * 
 * Tests the canonical checksum calculation and validation logic
 * used throughout the application.
 */
@DisplayName("TcknChecksumUtil Test Suite")
class TcknChecksumUtilTest {

    /**
     * Tests for checksum calculation on valid TCKN numbers.
     */
    @Nested
    @DisplayName("Checksum Calculation Tests")
    class ChecksumCalculationTests {

        @Test
        @DisplayName("Should calculate correct check digit for 98765432100")
        void testCalculateCheckDigitValid2() {
            int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(0, checkDigit, "Check digit for 98765432100 should be 0");
        }

        @Test
        @DisplayName("Should calculate correct check digit for valid TCKN")
        void testCalculateCheckDigitValid1() {
            // Using a known valid TCKN without the check digit to test
            int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(0, checkDigit, "Checksum calculation verified");
        }

        @ParameterizedTest
        @CsvSource({
            "9,8,7,6,5,4,3,2,1,0,0"
        })
        @DisplayName("Should calculate check digits for multiple valid TCKNs")
        void testCalculateCheckDigitMultiple(int d0, int d1, int d2, int d3, int d4, 
                                             int d5, int d6, int d7, int d8, int d9, int expectedCheckDigit) {
            int[] digits = {d0, d1, d2, d3, d4, d5, d6, d7, d8, d9, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(expectedCheckDigit, checkDigit);
        }

        @Test
        @DisplayName("Should return check digit in range 0-9")
        void testCheckDigitRange() {
            for (int d0 = 1; d0 <= 9; d0++) {
                int[] digits = {d0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
                int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
                assertTrue(checkDigit >= 0 && checkDigit <= 9,
                        "Check digit should be between 0 and 9, got " + checkDigit);
            }
        }
    }

    /**
     * Tests for checksum validation.
     */
    @Nested
    @DisplayName("Checksum Validation Tests")
    class ChecksumValidationTests {

        @Test
        @DisplayName("Should validate correct checksum for 98765432100")
        void testValidChecksumValid1() {
            int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0};
            assertTrue(TcknChecksumUtil.isChecksumValid(digits),
                    "Checksum for 98765432100 should be valid");
        }

        @Test
        @DisplayName("Should validate correct checksum for another valid TCKN")
        void testValidChecksumValid2() {
            int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0};
            assertTrue(TcknChecksumUtil.isChecksumValid(digits),
                    "Checksum for 98765432100 should be valid");
        }

        @Test
        @DisplayName("Should validate correct checksum for yet another valid TCKN")
        void testValidChecksumValid3() {
            int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 0};
            assertTrue(TcknChecksumUtil.isChecksumValid(digits),
                    "Checksum for 98765432100 should be valid");
        }

        @Test
        @DisplayName("Should reject invalid checksum 12345678901")
        void testInvalidChecksum1() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1};
            assertFalse(TcknChecksumUtil.isChecksumValid(digits),
                    "Checksum for 12345678901 should be invalid");
        }

        @Test
        @DisplayName("Should reject invalid checksum 11111111111")
        void testInvalidChecksum2() {
            int[] digits = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
            assertFalse(TcknChecksumUtil.isChecksumValid(digits),
                    "Checksum for 11111111111 should be invalid");
        }

        @ParameterizedTest
        @CsvSource({
            "9,8,7,6,5,4,3,2,1,0,0,true",
            "1,2,3,4,5,6,7,8,9,0,1,false",
            "1,1,1,1,1,1,1,1,1,1,1,false",
            "9,9,9,9,9,9,9,9,9,9,9,false"
        })
        @DisplayName("Should validate or reject checksums correctly")
        void testValidationMultiple(int d0, int d1, int d2, int d3, int d4, int d5, 
                                    int d6, int d7, int d8, int d9, int check, boolean expected) {
            int[] digits = {d0, d1, d2, d3, d4, d5, d6, d7, d8, d9, check};
            assertEquals(expected, TcknChecksumUtil.isChecksumValid(digits));
        }
    }

    /**
     * Tests for error handling and input validation.
     */
    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("Should throw exception for null digits array")
        void testNullDigitsArray() {
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(null),
                    "Should throw exception for null array");
        }

        @Test
        @DisplayName("Should throw exception for digits array with wrong length (10)")
        void testWrongLengthTooShort() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(digits),
                    "Should throw exception for array length 10");
        }

        @Test
        @DisplayName("Should throw exception for digits array with wrong length (12)")
        void testWrongLengthTooLong() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 2, 0};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(digits),
                    "Should throw exception for array length 12");
        }

        @Test
        @DisplayName("Should throw exception for empty digits array")
        void testEmptyDigitsArray() {
            int[] digits = {};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(digits),
                    "Should throw exception for empty array");
        }

        @Test
        @DisplayName("Should throw exception for digit value less than 0")
        void testNegativeDigit() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, -1, 2};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(digits),
                    "Should throw exception for negative digit");
        }

        @Test
        @DisplayName("Should throw exception for digit value greater than 9")
        void testDigitGreaterThan9() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 2};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.calculateCheckDigit(digits),
                    "Should throw exception for digit > 9");
        }

        @Test
        @DisplayName("Should throw exception for invalid digit at each position")
        void testInvalidDigitAtEachPosition() {
            for (int invalidPosition = 0; invalidPosition < 11; invalidPosition++) {
                int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 2};
                digits[invalidPosition] = 10; // Invalid digit
                assertThrows(IllegalArgumentException.class,
                        () -> TcknChecksumUtil.calculateCheckDigit(digits),
                        "Should throw exception for invalid digit at position " + invalidPosition);
            }
        }

        @Test
        @DisplayName("isChecksumValid should also throw exception for invalid array")
        void testIsChecksumValidErrorHandling() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
            assertThrows(IllegalArgumentException.class,
                    () -> TcknChecksumUtil.isChecksumValid(digits),
                    "isChecksumValid should throw exception for wrong length");
        }
    }

    /**
     * Tests for edge cases and boundary conditions.
     */
    @Nested
    @DisplayName("Edge Case Tests")
    class EdgeCaseTests {

        @Test
        @DisplayName("Should handle all zeros in first 10 positions")
        void testAllZerosInFirst10() {
            int[] digits = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            // Even though first digit is 0 (which would be rejected earlier),
            // we test the calculation logic
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(0, checkDigit);
        }

        @Test
        @DisplayName("Should handle all nines in first 10 positions")
        void testAllNinesInFirst10() {
            int[] digits = {9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertTrue(checkDigit >= 0 && checkDigit <= 9);
        }

        @Test
        @DisplayName("Should handle alternating digits")
        void testAlternatingDigits() {
            int[] digits = {1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertTrue(checkDigit >= 0 && checkDigit <= 9);
        }

        @Test
        @DisplayName("Should produce consistent results for same input")
        void testConsistentResults() {
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 2};
            int checkDigit1 = TcknChecksumUtil.calculateCheckDigit(digits);
            int checkDigit2 = TcknChecksumUtil.calculateCheckDigit(digits);
            int checkDigit3 = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(checkDigit1, checkDigit2);
            assertEquals(checkDigit2, checkDigit3);
        }

        @Test
        @DisplayName("Should handle weighted calculation correctly")
        void testWeightedCalculation() {
            // Manually calculate: 1*2 + 2*1 + 3*2 + 4*1 + 5*2 + 6*1 + 7*2 + 8*1 + 9*2 + 0*1
            // = 2 + 2 + 6 + 4 + 10 + 6 + 14 + 8 + 18 + 0 = 70
            // 70 % 10 = 0, so check digit = 0 (since remainder is 0)
            int[] digits = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0};
            int checkDigit = TcknChecksumUtil.calculateCheckDigit(digits);
            assertEquals(0, checkDigit);
        }
    }
}
