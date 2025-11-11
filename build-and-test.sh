#!/bin/bash

# Simple compile and run script for TCKN Validator tests

set -e

PROJECT_DIR="/Users/semihsakiz/DEVELOPER"
LIB_DIR="$PROJECT_DIR/lib"
SRC_DIR="$PROJECT_DIR/src/main/java"
TEST_SRC_DIR="$PROJECT_DIR/src/test/java"
BUILD_DIR="$PROJECT_DIR/build"
CLASS_DIR="$BUILD_DIR/classes"
TEST_CLASS_DIR="$BUILD_DIR/test-classes"

echo "================================================"
echo "TCKN Validator - Build and Test Script"
echo "================================================"

# Create directories
mkdir -p "$LIB_DIR" "$CLASS_DIR" "$TEST_CLASS_DIR"

echo ""
echo "Step 1: Downloading JUnit 5 dependencies..."
echo "================================================"

# Download JUnit 5 jars if not present
if [ ! -f "$LIB_DIR/junit-platform-console-standalone-1.9.3.jar" ]; then
    echo "Downloading JUnit Platform Console Standalone..."
    curl -s -L -o "$LIB_DIR/junit-platform-console-standalone-1.9.3.jar" \
        "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.9.3/junit-platform-console-standalone-1.9.3.jar"
    echo "✓ Downloaded"
else
    echo "✓ JUnit Platform Console already present"
fi

echo ""
echo "Step 2: Compiling source code..."
echo "================================================"

javac -d "$CLASS_DIR" -sourcepath "$SRC_DIR" \
    "$SRC_DIR/util/TcknChecksumUtil.java" \
    "$SRC_DIR/TcknValidator.java"

echo "✓ Source code compiled successfully"

echo ""
echo "Step 3: Compiling test code..."
echo "================================================"

javac -d "$TEST_CLASS_DIR" \
    -cp "$LIB_DIR/junit-platform-console-standalone-1.9.3.jar:$CLASS_DIR" \
    -sourcepath "$TEST_SRC_DIR" \
    "$TEST_SRC_DIR/TcknValidatorTest.java" \
    "$TEST_SRC_DIR/TcknChecksumUtilTest.java"

echo "✓ Test code compiled successfully"

echo ""
echo "Step 4: Running tests..."
echo "================================================"
echo ""

java -jar "$LIB_DIR/junit-platform-console-standalone-1.9.3.jar" \
    --class-path "$CLASS_DIR:$TEST_CLASS_DIR" \
    --scan-classpath

echo ""
echo "================================================"
echo "Build and Test Complete!"
echo "================================================"
