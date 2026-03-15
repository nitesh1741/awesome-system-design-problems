public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Allow 5 requests per second
        TokenBucketRateLimiter rateLimiter = new TokenBucketRateLimiter(5, 5);

        String clientId = "Nitesh";

        System.out.println("--- Rate Limiter Demo (5 req/sec) ---");

        for (int i = 1; i <= 15; i++) {
            boolean allowed = rateLimiter.allowRequest(clientId);
            System.out.println("Request " + i + ": " + (allowed ? "Allowed" : "Denied"));

            // Sleep to simulate request arrival rate
            // 100ms sleep -> 10 requests per second (should be rate limited after 5)
            Thread.sleep(100);
        }
    }
}
