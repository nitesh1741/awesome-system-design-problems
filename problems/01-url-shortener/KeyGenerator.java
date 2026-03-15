/**
 * Utility class for Base62 encoding and decoding.
 * Base62 characters are: [0-9, a-z, A-Z].
 */
public class KeyGenerator {

    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final char[] BASE62_CHARS = BASE62.toCharArray();
    private static final int BASE = BASE62.length();

    /**
     * Encodes a unique ID into a Base62 string.
     * Example: 125 -> "cb"
     */
    public static String encode(long id) {
        StringBuilder sb = new StringBuilder();
        if (id == 0) {
            return String.valueOf(BASE62_CHARS[0]);
        }
        while (id > 0) {
            sb.append(BASE62_CHARS[(int) (id % BASE)]);
            id /= BASE;
        }
        return sb.reverse().toString();
    }

    /**
     * Decodes a Base62 string back into a unique ID.
     * Example: "cb" -> 125
     */
    public static long decode(String str) {
        long id = 0;
        for (char c : str.toCharArray()) {
            if ('a' <= c && c <= 'z') {
                id = id * BASE + (c - 'a');
            } else if ('A' <= c && c <= 'Z') {
                id = id * BASE + (c - 'A' + 26);
            } else if ('0' <= c && c <= '9') {
                id = id * BASE + (c - '0' + 52);
            }
        }
        return id;
    }
}
