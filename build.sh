#!/bin/bash

# Create the bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files and output to bin directory
echo "Compiling Java files..."
javac -d bin src/*.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "To run the application, use: java -cp bin Main"
else
    echo "Compilation failed."
fi
