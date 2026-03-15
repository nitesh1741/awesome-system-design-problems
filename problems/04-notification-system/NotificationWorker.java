import java.util.concurrent.BlockingQueue;

public class NotificationWorker implements Runnable {

    private final BlockingQueue<NotificationRequest> queue;
    private final String workerId;

    public NotificationWorker(BlockingQueue<NotificationRequest> queue, String workerId) {
        this.queue = queue;
        this.workerId = workerId;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                // Take request from queue (blocks if empty)
                NotificationRequest request = queue.take();
                process(request);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + workerId + "] Interrupted, shutting down.");
        }
    }

    private void process(NotificationRequest request) {
        System.out.println("[" + workerId + "] Processing: " + request);
        try {
            // Simulate processing time (e.g., calling 3rd party API)
            Thread.sleep(500);
            System.out.println("[" + workerId + "] Sent " + request.getType() + " to " + request.getUserId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
