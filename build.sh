#!/bin/bash

echo "Building Real-Time Chat Application..."

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile server classes
echo "Compiling server classes..."
javac -d bin src/common/*.java src/server/*.java
if [ $? -ne 0 ]; then
    echo "Error compiling server classes"
    exit 1
fi

# Compile client classes
echo "Compiling client classes..."
javac -d bin src/common/*.java src/client/*.java
if [ $? -ne 0 ]; then
    echo "Error compiling client classes"
    exit 1
fi

echo "Build completed successfully!"
echo ""
echo "To run the application:"
echo "1. Start the server: java -cp bin server.ChatServer"
echo "2. Start clients: java -cp bin client.ChatClient"
echo ""

