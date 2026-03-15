import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter implements RateLimiter {

    private final Map<String, TokenBucket> clientBuckets = new ConcurrentHashMap<>();
    private final long capacity;
    private final long refillRate;

    public TokenBucketRateLimiter(long capacity, long refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
    }

    @Override
    public boolean allowRequest(String clientId) {
        TokenBucket bucket = clientBuckets.computeIfAbsent(clientId, k -> new TokenBucket(capacity, refillRate));
        return bucket.tryConsume();
    }
}
