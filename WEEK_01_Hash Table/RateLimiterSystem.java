import java.util.*;

class TokenBucket {

    int tokens;
    int maxTokens;
    long lastRefillTime;
    int refillRate; // tokens per hour

    public TokenBucket(int maxTokens) {
        this.maxTokens = maxTokens;
        this.tokens = maxTokens;
        this.refillRate = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }

    public void refill() {

        long currentTime = System.currentTimeMillis();
        long elapsedTime = currentTime - lastRefillTime;

        if (elapsedTime >= 3600000) { // 1 hour
            tokens = maxTokens;
            lastRefillTime = currentTime;
        }
    }

    public boolean allowRequest() {

        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    public int remainingTokens() {
        return tokens;
    }
}

public class RateLimiterSystem {

    HashMap<String, TokenBucket> clients = new HashMap<>();

    int LIMIT = 1000;

    public String checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(LIMIT));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {
            return "Allowed (" + bucket.remainingTokens() + " requests remaining)";
        } else {
            return "Denied (limit exceeded)";
        }
    }

    public void getRateLimitStatus(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket != null) {
            System.out.println("Used: " + (LIMIT - bucket.tokens));
            System.out.println("Remaining: " + bucket.tokens);
            System.out.println("Limit: " + LIMIT);
        }
    }

    public static void main(String[] args) {

        RateLimiterSystem limiter = new RateLimiterSystem();

        System.out.println(limiter.checkRateLimit("client123"));
        System.out.println(limiter.checkRateLimit("client123"));
        System.out.println(limiter.checkRateLimit("client123"));

        limiter.getRateLimitStatus("client123");
    }
}