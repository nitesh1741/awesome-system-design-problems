import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ChatServer {

    private final Map<String, UserSession> activeSessions = new ConcurrentHashMap<>();

    public void connect(UserSession session) {
        activeSessions.put(session.getUserId(), session);
        System.out.println(session.getUserId() + " connected.");
    }

    public void disconnect(String userId) {
        activeSessions.remove(userId);
        System.out.println(userId + " disconnected.");
    }

    public void sendMessage(Message message) {
        System.out.println("Server received: " + message);

        // 1. Persist message (Simulated)
        saveMessageToDB(message);

        // 2. Deliver to receiver
        UserSession receiverSession = activeSessions.get(message.getReceiverId());
        if (receiverSession != null) {
            receiverSession.receiveMessage(message);
        } else {
            System.out.println("User " + message.getReceiverId() + " is offline. Message queued for Push Notification.");
        }
    }

    private void saveMessageToDB(Message message) {
        // Simulation of saving to Cassandra/HBase
        // System.out.println("[DB] Message persisted.");
    }
}
