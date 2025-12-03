#!/bin/bash

# Build script for Simple OpenAI Java Client
# Compiles the Java source files with required dependencies

echo "Building Simple OpenAI Java Client..."

# Create classes directory
mkdir -p classes

# Compile main classes
echo "Compiling main classes..."
javac -cp "lib/*:src/main/java" -d classes src/main/java/com/example/openai/*.java

# Compile test classes (if needed)
echo "Compiling test classes..."
mkdir -p test-classes
javac -cp "lib/*:classes:src/main/java:src/test/java" -d test-classes src/test/java/com/example/openai/*.java

echo "Build completed successfully!"
echo "Compiled classes are in the 'classes' directory"