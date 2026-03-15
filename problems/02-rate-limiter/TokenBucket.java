public class TokenBucket {
    private final long capacity;
    private final long refillRatePerSecond;
    private double currentTokens;
    private long lastRefillTimestamp;

    public TokenBucket(long capacity, long refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
        this.currentTokens = capacity;
        this.lastRefillTimestamp = System.nanoTime();
    }

    public synchronized boolean tryConsume() {
        refill();
        if (currentTokens >= 1) {
            currentTokens -= 1;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.nanoTime();
        long timeElapsed = now - lastRefillTimestamp;
        // Convert nanoseconds to seconds for rate calculation
        double tokensToAdd = (timeElapsed / 1_000_000_000.0) * refillRatePerSecond;

        if (tokensToAdd > 0) {
            currentTokens = Math.min(capacity, currentTokens + tokensToAdd);
            lastRefillTimestamp = now;
        }
    }
}
