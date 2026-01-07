package common;

/**
 * Message class representing a chat message
 * Contains sender, content, timestamp, and type information
 */
public class Message {
    private String sender;
    private String content;
    private String timestamp;
    private MessageType type;
    
    public enum MessageType {
        CHAT,           // Regular chat message
        USER_JOINED,    // User joined the chat
        USER_LEFT,      // User left the chat
        SYSTEM          // System message
    }
    
    public Message(String sender, String content, MessageType type) {
        this.sender = sender;
        this.content = content;
        this.type = type;
        this.timestamp = java.time.LocalTime.now().toString();
    }
    
    // Getters and setters
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    
    public MessageType getType() { return type; }
    public void setType(MessageType type) { this.type = type; }
    
    /**
     * Serialize message to string format for network transmission
     */
    public String serialize() {
        return String.format("%s|%s|%s|%s", 
            sender, content, timestamp, type.toString());
    }
    
    /**
     * Deserialize string to Message object
     */
    public static Message deserialize(String data) {
        String[] parts = data.split("\\|", 4);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid message format");
        }
        
        Message message = new Message(parts[0], parts[1], MessageType.valueOf(parts[3]));
        message.setTimestamp(parts[2]);
        return message;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %s", timestamp, sender, content);
    }
}

