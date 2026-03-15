public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Create service with queue capacity 10 and 3 workers
        NotificationService service = new NotificationService(10, 3);

        System.out.println("--- Notification System Demo ---");

        // Send a burst of notifications
        service.sendNotification(new NotificationRequest("Nitesh", "Welcome!", NotificationType.EMAIL));
        service.sendNotification(new NotificationRequest("Dhiraj", "Your OTP is 1234", NotificationType.SMS));
        service.sendNotification(new NotificationRequest("Shubham", "New friend request", NotificationType.PUSH));
        service.sendNotification(new NotificationRequest("Rohit", "Weekly Digest", NotificationType.EMAIL));
        service.sendNotification(new NotificationRequest("Amit", "Payment Received", NotificationType.PUSH));

        // Wait for workers to process
        Thread.sleep(3000);

        System.out.println("--- Shutting Down ---");
        service.shutdown();
    }
}
