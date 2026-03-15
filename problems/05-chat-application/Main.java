public class Main {

    // Simple client implementation
    static class ChatClient implements UserSession {
        private final String userId;

        public ChatClient(String userId) {
            this.userId = userId;
        }

        @Override
        public String getUserId() {
            return userId;
        }

        @Override
        public void receiveMessage(Message message) {
            System.out.println(">>> [" + userId + " Received]: " + message.getContent() + " (from " + message.getSenderId() + ")");
        }
    }

    public static void main(String[] args) {
        ChatServer server = new ChatServer();
        System.out.println("--- Chat Application Demo ---");

        ChatClient nitesh = new ChatClient("Nitesh");
        ChatClient dhiraj = new ChatClient("Dhiraj");
        ChatClient shubham = new ChatClient("Shubham");

        // Nitesh and Dhiraj come online
        server.connect(nitesh);
        server.connect(dhiraj);

        // Nitesh sends message to Dhiraj
        Message msg1 = new Message("Nitesh", "Dhiraj", "Hello Dhiraj!");
        server.sendMessage(msg1);

        // Dhiraj replies
        Message msg2 = new Message("Dhiraj", "Nitesh", "Hi Nitesh, how are you?");
        server.sendMessage(msg2);

        // Nitesh tries to message Shubham (who is offline)
        Message msg3 = new Message("Nitesh", "Shubham", "Hey Shubham, are you there?");
        server.sendMessage(msg3);

        // Shubham comes online
        server.connect(shubham);
        // Note: In a real system, Shubham would pull offline messages here.
        
        // Shubham messages Nitesh
        Message msg4 = new Message("Shubham", "Nitesh", "Just joined!");
        server.sendMessage(msg4);
    }
}
