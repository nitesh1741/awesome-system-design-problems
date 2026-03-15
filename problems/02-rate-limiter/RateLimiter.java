public interface RateLimiter {
    /**
     * Checks if a request from the given client ID is allowed.
     * @param clientId The ID of the client (e.g., API Key, IP Address).
     * @return true if allowed, false if rate limit exceeded.
     */
    boolean allowRequest(String clientId);
}
