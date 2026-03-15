import java.time.LocalDateTime;

public class Message {
    private final String senderId;
    private final String receiverId;
    private final String content;
    private final LocalDateTime timestamp;

    public Message(String senderId, String receiverId, String content) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }

    public String getSenderId() {
        return senderId;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + senderId + " -> " + receiverId + ": " + content;
    }
}
