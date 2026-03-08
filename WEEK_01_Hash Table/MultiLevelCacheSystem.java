import java.util.*;

class VideoData {
    String videoId;
    String content;

    public VideoData(String videoId, String content) {
        this.videoId = videoId;
        this.content = content;
    }
}

public class MultiLevelCacheSystem {

    // L1 Cache (LRU)
    LinkedHashMap<String, VideoData> L1Cache;

    // L2 Cache
    HashMap<String, VideoData> L2Cache;

    // Simulated database
    HashMap<String, VideoData> database;

    int L1_LIMIT = 3;

    public MultiLevelCacheSystem() {

        L1Cache = new LinkedHashMap<String, VideoData>(L1_LIMIT, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, VideoData> eldest) {
                return size() > L1_LIMIT;
            }
        };

        L2Cache = new HashMap<>();
        database = new HashMap<>();
    }

    public void addVideoToDatabase(String id, String content) {
        database.put(id, new VideoData(id, content));
    }

    public VideoData getVideo(String videoId) {

        // L1 Cache
        if (L1Cache.containsKey(videoId)) {
            System.out.println("L1 Cache HIT");
            return L1Cache.get(videoId);
        }

        // L2 Cache
        if (L2Cache.containsKey(videoId)) {
            System.out.println("L2 Cache HIT → Promoted to L1");

            VideoData video = L2Cache.get(videoId);
            L1Cache.put(videoId, video);

            return video;
        }

        // Database
        if (database.containsKey(videoId)) {

            System.out.println("L3 Database HIT → Added to L2");

            VideoData video = database.get(videoId);

            L2Cache.put(videoId, video);

            return video;
        }

        System.out.println("Video not found");
        return null;
    }

    public void getStatistics() {

        System.out.println("L1 Cache Size: " + L1Cache.size());
        System.out.println("L2 Cache Size: " + L2Cache.size());
        System.out.println("Database Size: " + database.size());
    }

    public static void main(String[] args) {

        MultiLevelCacheSystem cache = new MultiLevelCacheSystem();

        cache.addVideoToDatabase("video1", "Movie A");
        cache.addVideoToDatabase("video2", "Movie B");
        cache.addVideoToDatabase("video3", "Movie C");

        cache.getVideo("video1");
        cache.getVideo("video1");

        cache.getVideo("video2");

        cache.getStatistics();
    }
}