import java.util.*;

class DNSEntry {

    String ipAddress;
    long expiryTime;

    public DNSEntry(String ipAddress, int ttlSeconds) {
        this.ipAddress = ipAddress;
        this.expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }
}

public class DNSCacheSystem {

    HashMap<String, DNSEntry> cache = new HashMap<>();

    int cacheHits = 0;
    int cacheMiss = 0;

    // Simulate upstream DNS lookup
    public String queryUpstream(String domain) {

        String ip = "192.168.1." + new Random().nextInt(255);

        System.out.println("Cache MISS → Query upstream → " + ip);

        cache.put(domain, new DNSEntry(ip, 10)); // TTL = 10 seconds

        return ip;
    }

    public String resolve(String domain) {

        DNSEntry entry = cache.get(domain);

        if (entry != null && !entry.isExpired()) {

            cacheHits++;
            System.out.println("Cache HIT → " + entry.ipAddress);
            return entry.ipAddress;

        } else {

            cacheMiss++;
            return queryUpstream(domain);
        }
    }

    public void removeExpiredEntries() {

        Iterator<Map.Entry<String, DNSEntry>> iterator = cache.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<String, DNSEntry> entry = iterator.next();

            if (entry.getValue().isExpired()) {
                iterator.remove();
            }
        }
    }

    public void getCacheStats() {

        int total = cacheHits + cacheMiss;

        double hitRate = (total == 0) ? 0 : (cacheHits * 100.0 / total);

        System.out.println("Cache Hits: " + cacheHits);
        System.out.println("Cache Miss: " + cacheMiss);
        System.out.println("Hit Rate: " + hitRate + "%");
    }

    public static void main(String[] args) throws Exception {

        DNSCacheSystem dns = new DNSCacheSystem();

        dns.resolve("google.com");
        dns.resolve("google.com");

        Thread.sleep(11000); // wait for TTL expiry

        dns.resolve("google.com");

        dns.getCacheStats();
    }
}