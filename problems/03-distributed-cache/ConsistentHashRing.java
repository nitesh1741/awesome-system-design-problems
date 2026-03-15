import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.SortedMap;
import java.util.TreeMap;

public class ConsistentHashRing {

    private final SortedMap<Long, CacheNode> ring = new TreeMap<>();
    private final int numberOfReplicas; // Virtual nodes per physical node

    public ConsistentHashRing(int numberOfReplicas) {
        this.numberOfReplicas = numberOfReplicas;
    }

    public void addNode(CacheNode node) {
        for (int i = 0; i < numberOfReplicas; i++) {
            long hash = hash(node.getNodeId() + "-" + i);
            ring.put(hash, node);
        }
    }

    public void removeNode(CacheNode node) {
        for (int i = 0; i < numberOfReplicas; i++) {
            long hash = hash(node.getNodeId() + "-" + i);
            ring.remove(hash);
        }
    }

    public CacheNode getNode(String key) {
        if (ring.isEmpty()) {
            return null;
        }
        long hash = hash(key);
        if (!ring.containsKey(hash)) {
            SortedMap<Long, CacheNode> tailMap = ring.tailMap(hash);
            hash = tailMap.isEmpty() ? ring.firstKey() : tailMap.firstKey();
        }
        return ring.get(hash);
    }

    private long hash(String key) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(key.getBytes(StandardCharsets.UTF_8));
            // Convert first 8 bytes to long
            long result = 0;
            for (int i = 0; i < 8; i++) {
                result = (result << 8) | (digest[i] & 0xFF);
            }
            return result;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 not supported", e);
        }
    }
}
