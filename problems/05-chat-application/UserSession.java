public interface UserSession {
    String getUserId();
    void receiveMessage(Message message);
}
