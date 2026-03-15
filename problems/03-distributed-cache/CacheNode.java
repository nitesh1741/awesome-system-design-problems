public class CacheNode {
    private final String nodeId;
    private final String ipAddress;

    public CacheNode(String nodeId, String ipAddress) {
        this.nodeId = nodeId;
        this.ipAddress = ipAddress;
    }

    public String getNodeId() {
        return nodeId;
    }

    @Override
    public String toString() {
        return nodeId + "(" + ipAddress + ")";
    }
}
