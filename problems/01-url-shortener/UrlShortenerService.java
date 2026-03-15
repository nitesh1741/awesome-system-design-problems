import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service to handle URL shortening logic.
 * In a real system, the ConcurrentHashMap would be replaced by a Distributed Key-Value Store (Redis/DynamoDB).
 */
public class UrlShortenerService {

    // Simulating a database with an auto-increment ID
    private final AtomicLong idCounter = new AtomicLong(100000); // Start from 100000 for non-trivial short keys
    private final ConcurrentHashMap<String, String> keyToUrlMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> urlToKeyMap = new ConcurrentHashMap<>();

    private static final String DOMAIN = "http://tiny.url/";

    /**
     * Shortens a given long URL.
     * @param longUrl The original URL.
     * @return The full short URL (e.g., http://tiny.url/AbC).
     */
    public String shorten(String longUrl) {
        if (urlToKeyMap.containsKey(longUrl)) {
            return DOMAIN + urlToKeyMap.get(longUrl);
        }

        long id = idCounter.getAndIncrement();
        String shortKey = KeyGenerator.encode(id);

        keyToUrlMap.put(shortKey, longUrl);
        urlToKeyMap.put(longUrl, shortKey); // To avoid duplicates

        return DOMAIN + shortKey;
    }

    /**
     * Retrieves the original long URL from a short key.
     * @param shortKey The key part of the short URL (e.g., "AbC").
     * @return The original long URL, or null if not found.
     */
    public String getLongUrl(String shortKey) {
        return keyToUrlMap.get(shortKey);
    }
}
