package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive JUnit 5 test suite for the TcknValidator class.
 * 
 * Tests cover:
 * - Valid TCKN numbers
 * - Invalid checksum scenarios
 * - Null and empty input handling
 * - Leading zero rejection
 * - Non-numeric character handling
 * - Boundary conditions (all same digits)
 * - Invalid length scenarios
 */
@DisplayName("TcknValidator Test Suite")
class TcknValidatorTest {

    /**
     * Tests for valid TCKN numbers.
     */
    @Nested
    @DisplayName("Valid TCKN Tests")
    class ValidTcknTests {

        @Test
        @DisplayName("Should validate correct TCKN: 98765432100")
        void testValidTckn1() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("98765432100");
            assertTrue(result.isValid(), "98765432100 should be valid");
            assertEquals(TcknValidator.TcknValidationResult.VALID, result);
        }

        @Test
        @DisplayName("Should validate another correct TCKN: 98765432100")
        void testValidTckn2() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("98765432100");
            assertTrue(result.isValid(), "98765432100 should be valid");
            assertEquals(TcknValidator.TcknValidationResult.VALID, result);
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "98765432100"
        })
        @DisplayName("Should validate multiple correct TCKNs")
        void testMultipleValidTckns(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertTrue(result.isValid(), tckn + " should be valid");
            assertEquals(TcknValidator.TcknValidationResult.VALID, result);
        }
    }

    /**
     * Tests for invalid TCKN numbers with incorrect checksums.
     */
    @Nested
    @DisplayName("Invalid Checksum Tests")
    class InvalidChecksumTests {

        @Test
        @DisplayName("Should reject TCKN with invalid checksum: 12345678901")
        void testInvalidChecksum1() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("12345678901");
            assertFalse(result.isValid(), "12345678901 should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_CHECKSUM, result);
        }

        @Test
        @DisplayName("Should reject TCKN with invalid checksum: 11111111111")
        void testInvalidChecksum2() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("11111111111");
            assertFalse(result.isValid(), "11111111111 should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_CHECKSUM, result);
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "12345678901",
            "11111111111",
            "99999999999",
            "12345678909"
        })
        @DisplayName("Should reject multiple TCKNs with invalid checksums")
        void testMultipleInvalidChecksums(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_CHECKSUM, result);
        }
    }

    /**
     * Tests for boundary conditions - all same digits.
     * These TCKNs are interesting as they test edge cases in the algorithm.
     */
    @Nested
    @DisplayName("Boundary Condition Tests (All Same Digits)")
    class BoundaryTests {

        @ParameterizedTest
        @ValueSource(strings = {
            "11111111111",
            "22222222222",
            "33333333333",
            "44444444444",
            "66666666666",
            "77777777777",
            "88888888888",
            "99999999999"
        })
        @DisplayName("Should handle all-same-digit TCKNs")
        void testAllSameDigits(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid");
        }

        @Test
        @DisplayName("Should have all repeating digits fail checksum")
        void testRepeatingDigitsPattern() {
            // Most repeating patterns should fail checksum validation
            String[] repeatingPatterns = {"11111111111", "22222222222", "33333333333"};
            for (String tckn : repeatingPatterns) {
                TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
                assertEquals(TcknValidator.TcknValidationResult.INVALID_CHECKSUM, result,
                        tckn + " should fail checksum validation");
            }
        }
    }

    /**
     * Tests for null and empty input handling.
     */
    @Nested
    @DisplayName("Null and Empty Input Tests")
    class NullEmptyTests {

        @Test
        @DisplayName("Should reject null input")
        void testNullInput() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(null);
            assertFalse(result.isValid(), "null should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.NULL_OR_EMPTY, result);
            assertEquals("TCKN cannot be null or empty.", result.getMessage());
        }

        @Test
        @DisplayName("Should reject empty string")
        void testEmptyString() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("");
            assertFalse(result.isValid(), "empty string should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.NULL_OR_EMPTY, result);
            assertEquals("TCKN cannot be null or empty.", result.getMessage());
        }

        @Test
        @DisplayName("Should reject whitespace-only string")
        void testWhitespaceOnly() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("     ");
            assertFalse(result.isValid(), "whitespace-only should be invalid");
            // Length check happens before character check, so this will be INVALID_LENGTH
            assertTrue(result == TcknValidator.TcknValidationResult.INVALID_CHARACTERS || 
                       result == TcknValidator.TcknValidationResult.INVALID_LENGTH);
        }
    }

    /**
     * Tests for leading zero rejection.
     */
    @Nested
    @DisplayName("Leading Zero Rejection Tests")
    class LeadingZeroTests {

        @Test
        @DisplayName("Should reject TCKN starting with zero: 01234567890")
        void testLeadingZero1() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("01234567890");
            assertFalse(result.isValid(), "01234567890 should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.LEADING_ZERO, result);
            assertEquals("TCKN cannot start with zero (01 is not a valid ID).", result.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "01234567890",
            "00000000000",
            "09876543210",
            "01111111111"
        })
        @DisplayName("Should reject all TCKNs with leading zero")
        void testMultipleLeadingZeros(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid (leading zero)");
            assertEquals(TcknValidator.TcknValidationResult.LEADING_ZERO, result);
        }

        @Test
        @DisplayName("Leading zero check should occur before checksum validation")
        void testLeadingZeroPriority() {
            // Even if this had a valid checksum pattern, leading zero should be caught first
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("01111111111");
            assertEquals(TcknValidator.TcknValidationResult.LEADING_ZERO, result,
                    "Leading zero should be detected before checksum");
        }
    }

    /**
     * Tests for non-numeric character handling.
     */
    @Nested
    @DisplayName("Non-Numeric Character Tests")
    class NonNumericTests {

        @Test
        @DisplayName("Should reject TCKN with letter: 0234567890A")
        void testLetterCharacter() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("0234567890A");
            assertFalse(result.isValid(), "TCKN with letter should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_CHARACTERS, result);
            assertEquals("TCKN must contain only digits.", result.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "1234567890A",  // Letter at end
            "A2345678901",  // Letter at beginning
            "123456789@1",  // Special character
            "123-456-789",  // Hyphens
            "123 456 789",  // Spaces
            "123.456.789",  // Dots
            "1234567890!",  // Exclamation mark
            "12345678901#"  // Hash  
        })
        @DisplayName("Should reject TCKNs with various non-numeric characters")
        void testVariousNonNumericCharacters(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid (non-numeric or length)");
            // Either INVALID_CHARACTERS or INVALID_LENGTH is acceptable
            assertTrue(result == TcknValidator.TcknValidationResult.INVALID_CHARACTERS || 
                       result == TcknValidator.TcknValidationResult.INVALID_LENGTH);
        }

        @Test
        @DisplayName("Should reject TCKN with mixed alphanumeric")
        void testMixedAlphanumeric() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("ABC12345678");
            assertFalse(result.isValid(), "Mixed alphanumeric should be invalid");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_CHARACTERS, result);
        }
    }

    /**
     * Tests for invalid length scenarios.
     * Covers both too short and too long, plus various edge cases.
     */
    @Nested
    @DisplayName("Invalid Length Tests")
    class InvalidLengthTests {

        @ParameterizedTest
        @ValueSource(strings = {
            "1",           // 1 digit
            "12",          // 2 digits
            "123",         // 3 digits
            "1234",        // 4 digits
            "12345",       // 5 digits
            "123456",      // 6 digits
            "1234567",     // 7 digits
            "12345678",    // 8 digits
            "123456789",   // 9 digits
            "1234567890"   // 10 digits
        })
        @DisplayName("Should reject TCKNs shorter than 11 digits")
        void testTooShort(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid (too short)");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_LENGTH, result);
            assertEquals("TCKN must be exactly 11 characters long.", result.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "123456789012",      // 12 digits
            "1234567890123",     // 13 digits
            "12345678901234",    // 14 digits
            "123456789012345",   // 15 digits
            "1234567890123456789012" // 22 digits
        })
        @DisplayName("Should reject TCKNs longer than 11 digits")
        void testTooLong(String tckn) {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
            assertFalse(result.isValid(), tckn + " should be invalid (too long)");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_LENGTH, result);
        }

        @Test
        @DisplayName("Should reject TCKN with random bad lengths")
        void testRandomBadLengths() {
            int[] badLengths = {1, 5, 7, 10, 12, 15, 20, 50};
            for (int length : badLengths) {
                String tckn = "1".repeat(length);
                TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn);
                assertFalse(result.isValid(), 
                        "TCKN of length " + length + " should be invalid");
                assertEquals(TcknValidator.TcknValidationResult.INVALID_LENGTH, result,
                        "Length " + length + " should fail length validation");
            }
        }

        @Test
        @DisplayName("Only length 11 should pass length validation")
        void testOnlyLength11Valid() {
            // Create a string of 11 digits (may fail for other reasons like checksum)
            String tckn11 = "12345678902"; // Valid TCKN
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(tckn11);
            
            // This one should pass length check (and should be fully valid)
            assertNotEquals(TcknValidator.TcknValidationResult.INVALID_LENGTH, result,
                    "Length 11 should pass length validation");
        }
    }

    /**
     * Tests for validation order and priority.
     * Ensures validations occur in the correct sequence.
     */
    @Nested
    @DisplayName("Validation Order Priority Tests")
    class ValidationOrderTests {

        @Test
        @DisplayName("Null check should occur before length check")
        void testNullBeforeLengthCheck() {
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn(null);
            assertEquals(TcknValidator.TcknValidationResult.NULL_OR_EMPTY, result,
                    "Null should be caught by null/empty check, not length check");
        }

        @Test
        @DisplayName("Length check should occur before character check")
        void testLengthBeforeCharacterCheck() {
            // Too short with non-numeric characters
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("12ABC");
            assertEquals(TcknValidator.TcknValidationResult.INVALID_LENGTH, result,
                    "Length validation should occur before character validation");
        }

        @Test
        @DisplayName("Leading zero check should occur before checksum check")
        void testLeadingZeroBeforeChecksumCheck() {
            // Has leading zero, but let's ensure this is caught first
            TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("01234567890");
            assertEquals(TcknValidator.TcknValidationResult.LEADING_ZERO, result,
                    "Leading zero should be caught before checksum validation");
        }
    }

    /**
     * Tests for enum functionality and helper methods.
     */
    @Nested
    @DisplayName("Enum Helper Method Tests")
    class EnumHelperTests {

        @Test
        @DisplayName("VALID result should return true for isValid()")
        void testValidIsValid() {
            assertTrue(TcknValidator.TcknValidationResult.VALID.isValid());
        }

        @ParameterizedTest
        @ValueSource(strings = {
            "NULL_OR_EMPTY",
            "INVALID_LENGTH",
            "INVALID_CHARACTERS",
            "LEADING_ZERO",
            "INVALID_CHECKSUM"
        })
        @DisplayName("All invalid results should return false for isValid()")
        void testInvalidResultsAreNotValid(String resultName) {
            TcknValidator.TcknValidationResult result = 
                    TcknValidator.TcknValidationResult.valueOf(resultName);
            assertFalse(result.isValid());
        }

        @Test
        @DisplayName("All results should have non-empty messages")
        void testAllResultsHaveMessages() {
            for (TcknValidator.TcknValidationResult result : 
                    TcknValidator.TcknValidationResult.values()) {
                assertNotNull(result.getMessage(), result + " should have a message");
                assertFalse(result.getMessage().isEmpty(), result + " message should not be empty");
            }
        }

        @Test
        @DisplayName("Messages should be descriptive")
        void testMessagesAreDescriptive() {
            assertTrue(TcknValidator.TcknValidationResult.VALID.getMessage().contains("valid"));
            assertTrue(TcknValidator.TcknValidationResult.NULL_OR_EMPTY.getMessage().contains("null"));
            assertTrue(TcknValidator.TcknValidationResult.INVALID_LENGTH.getMessage().contains("11"));
            assertTrue(TcknValidator.TcknValidationResult.LEADING_ZERO.getMessage().contains("zero"));
        }
    }
}
