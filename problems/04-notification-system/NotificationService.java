import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class NotificationService {

    private final BlockingQueue<NotificationRequest> queue;
    private final ExecutorService workerPool;

    public NotificationService(int queueCapacity, int numberOfWorkers) {
        this.queue = new LinkedBlockingQueue<>(queueCapacity);
        this.workerPool = Executors.newFixedThreadPool(numberOfWorkers);

        // Start workers
        for (int i = 0; i < numberOfWorkers; i++) {
            workerPool.submit(new NotificationWorker(queue, "Worker-" + i));
        }
    }

    public void sendNotification(NotificationRequest request) {
        try {
            System.out.println("[Service] Accepted request: " + request);
            queue.put(request); // Blocks if queue is full (Backpressure)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Service interrupted while queueing notification.");
        }
    }

    public void shutdown() {
        workerPool.shutdownNow();
    }
}
