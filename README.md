# Real-Time Chat Application

A full-stack real-time messaging system built with Java Socket Programming.

## Features

- Real-time messaging between multiple users
- Client-server architecture using Java Sockets
- Multithreading support for handling multiple clients
- GUI interface using Java Swing
- User management and message broadcasting
- Error handling and connection management

## Project Structure

```
src/
├── server/
│   ├── ChatServer.java          # Main server class
│   ├── ClientHandler.java       # Handles individual client connections
│   └── User.java               # User data model
├── client/
│   ├── ChatClient.java         # Main client class
│   ├── ClientGUI.java          # Swing GUI for client
│   └── MessageListener.java    # Handles incoming messages
└── common/
    └── Message.java            # Message data model
```

## How to Run

1. **Start the Server:**
   ```bash
   javac -d bin src/server/*.java src/common/*.java
   java -cp bin server.ChatServer
   ```

2. **Start Clients:**
   ```bash
   javac -d bin src/client/*.java src/common/*.java
   java -cp bin client.ChatClient
   ```

## Technical Details

- **Server Port:** 12345 (configurable)
- **Protocol:** TCP Socket communication
- **Threading:** Each client runs in a separate thread
- **GUI:** Java Swing for user interface
- **Message Format:** JSON-like string format

## Learning Objectives

- Java Socket Programming (Socket, ServerSocket)
- Multithreading and concurrent programming
- Client-server architecture
- I/O streams and network communication
- GUI development with Swing
- Error handling and exception management

