public class Main {
    public static void main(String[] args) {
        UrlShortenerService service = new UrlShortenerService();

        String longUrl1 = "https://www.google.com/search?q=system+design";
        String longUrl2 = "https://www.wikipedia.org/";

        System.out.println("--- URL Shortener Demo ---");

        // Shorten URL 1
        String shortUrl1 = service.shorten(longUrl1);
        System.out.println("Original: " + longUrl1);
        System.out.println("Shortened: " + shortUrl1);

        // Shorten URL 2
        String shortUrl2 = service.shorten(longUrl2);
        System.out.println("Original: " + longUrl2);
        System.out.println("Shortened: " + shortUrl2);

        // Retrieve URL 1
        // Extract key from "http://tiny.url/..."
        String key1 = shortUrl1.substring(shortUrl1.lastIndexOf("/") + 1);
        String retrievedUrl1 = service.getLongUrl(key1);
        System.out.println("Retrieved from key '" + key1 + "': " + retrievedUrl1);

        // Retrieve URL 2
        String key2 = shortUrl2.substring(shortUrl2.lastIndexOf("/") + 1);
        String retrievedUrl2 = service.getLongUrl(key2);
        System.out.println("Retrieved from key '" + key2 + "': " + retrievedUrl2);
    }
}
