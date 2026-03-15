public class NotificationRequest {
    private final String userId;
    private final String content;
    private final NotificationType type;

    public NotificationRequest(String userId, String content, NotificationType type) {
        this.userId = userId;
        this.content = content;
        this.type = type;
    }

    public String getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

    public NotificationType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "NotificationRequest{userId='" + userId + "', type=" + type + ", content='" + content + "'}";
    }
}
