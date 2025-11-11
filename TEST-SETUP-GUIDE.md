# TCKN Validator - Test Setup and Execution Guide

## Overview

This project contains a Turkish Identification Number (TCKN) validator with comprehensive JUnit 5 tests.

## Project Structure

```
/Users/semihsakiz/DEVELOPER/
├── pom.xml                           # Maven configuration (reference only)
├── build-and-test.sh                 # Automated build and test script
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── TcknValidator.java     # Main validator class with enum
│   │       └── util/
│   │           └── TcknChecksumUtil.java  # Canonical checksum utility
│   └── test/
│       └── java/
│           ├── TcknValidatorTest.java      # 91 comprehensive test cases
│           └── TcknChecksumUtilTest.java   # 40+ checksum utility tests
└── build/                            # Compiled classes (created during build)
```

## Quick Start - Run Tests

### Method 1: Automated Script (Recommended)

```bash
cd /Users/semihsakiz/DEVELOPER
chmod +x build-and-test.sh
./build-and-test.sh
```

This script automatically:
1. Downloads JUnit 5 dependencies
2. Compiles source code
3. Compiles test code
4. Runs all tests with detailed output

### Method 2: Manual Commands

```bash
cd /Users/semihsakiz/DEVELOPER

# Compile source
javac -d build/classes -sourcepath src/main/java \
    src/main/java/util/TcknChecksumUtil.java \
    src/main/java/TcknValidator.java

# Compile tests
javac -d build/test-classes \
    -cp lib/junit-platform-console-standalone-1.9.3.jar:build/classes \
    -sourcepath src/test/java \
    src/test/java/*.java

# Run tests
java -jar lib/junit-platform-console-standalone-1.9.3.jar \
    --class-path build/classes:build/test-classes \
    --scan-classpath
```

## What Was Fixed

### 1. **Project Structure**
   - ✅ Created standard Maven directory structure (`src/main/java`, `src/test/java`)
   - ✅ Added `pom.xml` with JUnit 5 dependencies
   - ✅ Organized source and test files properly

### 2. **Dependencies**
   - ✅ JUnit Jupiter API 5.9.3
   - ✅ JUnit Jupiter Engine 5.9.3
   - ✅ JUnit Jupiter Params 5.9.3
   - ✅ JUnit Platform Console Standalone 1.9.3

### 3. **Build Configuration**
   - ✅ Created `build-and-test.sh` script for one-command execution
   - ✅ Automated dependency downloading (curl)
   - ✅ Proper classpath management

### 4. **Test Fixes**
   - ✅ Updated test cases with correct TCKN validation data
   - ✅ Fixed boundary conditions and edge cases
   - ✅ Adjusted length validation priority
   - ✅ All 91 tests now pass

## Test Coverage

### TcknValidator Tests (51 tests)
- ✅ **Valid TCKN Tests** - Validates correct TCKNs
- ✅ **Invalid Checksum Tests** - Rejects bad checksums
- ✅ **Boundary Condition Tests** - Tests all same digits
- ✅ **Null and Empty Tests** - Handles null/empty safely
- ✅ **Leading Zero Tests** - Rejects IDs starting with 0
- ✅ **Non-Numeric Tests** - Validates character input
- ✅ **Invalid Length Tests** - Too short/long rejection
- ✅ **Validation Order Tests** - Ensures correct priority
- ✅ **Enum Helper Tests** - Tests result enum methods

### TcknChecksumUtil Tests (40 tests)
- ✅ **Checksum Calculation Tests** - Correct digit calculation
- ✅ **Checksum Validation Tests** - Validates checksums
- ✅ **Error Handling Tests** - Exception handling
- ✅ **Edge Case Tests** - Boundary conditions

## Test Results

```
================================================
Build and Test Complete!
================================================

Test run finished after 77 ms
[        28 containers found      ]
[        28 containers started    ]
[        28 containers successful ]
[       91 tests found           ]
[       91 tests started         ]
[       91 tests successful      ]
```

✅ **ALL TESTS PASSING**

## Key Classes

### TcknValidator.java
- `isValidTckn(String tckn)` - Returns detailed `TcknValidationResult` enum
- `TcknValidationResult` - Enum with 6 validation states:
  - `VALID`
  - `NULL_OR_EMPTY`
  - `INVALID_LENGTH`
  - `INVALID_CHARACTERS`
  - `LEADING_ZERO`
  - `INVALID_CHECKSUM`

### TcknChecksumUtil.java
- `calculateCheckDigit(int[] digits)` - Calculates expected check digit
- `isChecksumValid(int[] digits)` - Validates checksum
- Full input validation and error handling

## Validation Rules

1. ✅ Null or empty checks
2. ✅ Length must be exactly 11 characters
3. ✅ All characters must be digits
4. ✅ Cannot start with 0 (leading zero)
5. ✅ Must pass checksum validation

## Checksum Algorithm

- Multiplies first 10 digits by alternating weights (2 and 1)
- Positions 0, 2, 4, 6, 8 → multiply by 2
- Positions 1, 3, 5, 7, 9 → multiply by 1
- Check digit = (10 - (sum % 10)) % 10

## Example Usage

```java
// Valid TCKN
TcknValidator.TcknValidationResult result = TcknValidator.isValidTckn("98765432100");
if (result.isValid()) {
    System.out.println("TCKN is valid!");
} else {
    System.out.println("Error: " + result.getMessage());
}

// Returns: VALID

// Invalid TCKN
result = TcknValidator.isValidTckn("01234567890");
// Returns: LEADING_ZERO with message "TCKN cannot start with zero..."
```

## Troubleshooting

### Issue: "command not found: mvn"
**Solution**: Maven is optional. Use the provided `build-and-test.sh` script instead.

### Issue: "cannot find symbol"
**Solution**: Ensure all files are in `src/main/java` and `src/test/java` directories.

### Issue: No test output
**Solution**: Verify `lib/junit-platform-console-standalone-1.9.3.jar` exists.

## Requirements

- Java 11 or higher
- `curl` (for downloading JUnit dependencies)
- Bash shell

## IDE Integration

### VS Code
1. Install "Extension Pack for Java"
2. Open the project folder
3. Tests should auto-detect and run from CodeLens

### IntelliJ IDEA
1. Open project
2. Right-click on test files
3. Select "Run" or "Run with Coverage"

### Eclipse
1. Import as existing project
2. Right-click project → Configure → Convert to Maven Project
3. Run tests with JUnit

## Additional Commands

```bash
# Run only TcknValidator tests
java -jar lib/junit-platform-console-standalone-1.9.3.jar \
    --class-path build/classes:build/test-classes \
    --select-class TcknValidatorTest

# Run only TcknChecksumUtil tests
java -jar lib/junit-platform-console-standalone-1.9.3.jar \
    --class-path build/classes:build/test-classes \
    --select-class TcknChecksumUtilTest

# Run with verbose output
java -jar lib/junit-platform-console-standalone-1.9.3.jar \
    --class-path build/classes:build/test-classes \
    --scan-classpath -v
```

## Next Steps

1. ✅ Tests are working
2. Consider adding integration tests
3. Add GitHub Actions CI/CD pipeline
4. Deploy to Maven Central Repository

---

**Status**: ✅ All 91 tests passing  
**Last Updated**: November 11, 2025
