package server;

/**
 * User class representing a connected client
 * Contains user information and socket connection
 */
public class User {
    private String username;
    private java.net.Socket socket;
    private java.io.PrintWriter out;
    private java.io.BufferedReader in;
    private boolean isConnected;
    
    public User(String username, java.net.Socket socket) {
        this.username = username;
        this.socket = socket;
        this.isConnected = true;
        
        try {
            this.out = new java.io.PrintWriter(socket.getOutputStream(), true);
            this.in = new java.io.BufferedReader(new java.io.InputStreamReader(socket.getInputStream()));
        } catch (java.io.IOException e) {
            System.err.println("Error creating I/O streams for user " + username + ": " + e.getMessage());
            this.isConnected = false;
        }
    }
    
    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public java.net.Socket getSocket() { return socket; }
    
    public java.io.PrintWriter getOut() { return out; }
    
    public java.io.BufferedReader getIn() { return in; }
    
    public boolean isConnected() { return isConnected; }
    public void setConnected(boolean connected) { this.isConnected = connected; }
    
    /**
     * Send a message to this user
     */
    public void sendMessage(String message) {
        if (out != null && isConnected) {
            out.println(message);
        }
    }
    
    /**
     * Close the user's connection
     */
    public void close() {
        isConnected = false;
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (java.io.IOException e) {
            System.err.println("Error closing connection for user " + username + ": " + e.getMessage());
        }
    }
    
    @Override
    public String toString() {
        return username + " (" + (isConnected ? "connected" : "disconnected") + ")";
    }
}

