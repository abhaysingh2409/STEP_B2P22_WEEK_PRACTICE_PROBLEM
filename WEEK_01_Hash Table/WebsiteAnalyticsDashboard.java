import java.util.*;

public class WebsiteAnalyticsDashboard {

    // page -> visit count
    HashMap<String, Integer> pageViews = new HashMap<>();

    // page -> unique visitors
    HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // traffic source -> count
    HashMap<String, Integer> trafficSources = new HashMap<>();

    // Process page view event
    public void processEvent(String url, String userId, String source) {

        // Count page views
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        // Count traffic source
        trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);
    }

    // Show dashboard
    public void getDashboard() {

        System.out.println("Top Pages:");

        // Sort pages by visit count
        List<Map.Entry<String, Integer>> pages =
                new ArrayList<>(pageViews.entrySet());

        pages.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(10, pages.size());

        for (int i = 0; i < limit; i++) {

            String page = pages.get(i).getKey();
            int views = pages.get(i).getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println((i + 1) + ". " + page +
                    " - " + views + " views (" + unique + " unique)");
        }

        System.out.println("\nTraffic Sources:");

        int total = 0;
        for (int count : trafficSources.values()) {
            total += count;
        }

        for (String source : trafficSources.keySet()) {

            int count = trafficSources.get(source);
            double percent = (count * 100.0) / total;

            System.out.println(source + ": " +
                    String.format("%.1f", percent) + "%");
        }
    }

    public static void main(String[] args) {

        WebsiteAnalyticsDashboard analytics =
                new WebsiteAnalyticsDashboard();

        analytics.processEvent("/article/breaking-news", "user1", "Google");
        analytics.processEvent("/article/breaking-news", "user2", "Facebook");
        analytics.processEvent("/sports/championship", "user3", "Direct");
        analytics.processEvent("/article/breaking-news", "user3", "Google");
        analytics.processEvent("/sports/championship", "user4", "Google");

        analytics.getDashboard();
    }
}