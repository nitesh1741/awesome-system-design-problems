import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a ring with 3 virtual nodes per physical node
        ConsistentHashRing ring = new ConsistentHashRing(3);

        CacheNode node1 = new CacheNode("Node1", "192.168.1.1");
        CacheNode node2 = new CacheNode("Node2", "192.168.1.2");
        CacheNode node3 = new CacheNode("Node3", "192.168.1.3");

        ring.addNode(node1);
        ring.addNode(node2);
        ring.addNode(node3);

        List<String> keys = Arrays.asList("Nitesh", "Dhiraj", "Shubham", "Rohit", "Amit");

        System.out.println("--- Initial Distribution ---");
        for (String key : keys) {
            System.out.println("Key '" + key + "' -> " + ring.getNode(key));
        }

        System.out.println("\n--- Removing Node2 ---");
        ring.removeNode(node2);

        System.out.println("--- New Distribution ---");
        for (String key : keys) {
            System.out.println("Key '" + key + "' -> " + ring.getNode(key));
        }
        
        System.out.println("\n(Notice that keys mapped to Node1 and Node3 likely stayed put, while Node2 keys moved)");
    }
}
