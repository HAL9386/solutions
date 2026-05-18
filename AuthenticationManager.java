import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class AuthenticationManager {
    private final int TTL;
    private final Map<String, Integer> expireById = new HashMap<>();
    private final Deque<TokenRecord> queue = new ArrayDeque<>();

    public AuthenticationManager(int timeToLive) {
        this.TTL = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        int expireTime = currentTime + TTL;
        expireById.put(tokenId, expireTime);
        queue.offerLast(new TokenRecord(tokenId, expireTime));
    }

    public void renew(String tokenId, int currentTime) {
        cleanup(currentTime);
        if (!expireById.containsKey(tokenId)) {
            return;
        }

        int expireTime = currentTime + TTL;
        expireById.put(tokenId, expireTime);
        queue.offerLast(new TokenRecord(tokenId, expireTime));
    }

    public int countUnexpiredTokens(int currentTime) {
        cleanup(currentTime);
        return expireById.size();
    }

    private void cleanup(int currentTime) {
        while (!queue.isEmpty() && queue.peekFirst().expireTime <= currentTime) {
            TokenRecord token = queue.pollFirst();
            Integer latestExpireTime = expireById.get(token.tokenId);
            if (latestExpireTime != null && latestExpireTime == token.expireTime) {
                expireById.remove(token.tokenId);
            }
        }
    }

    private static class TokenRecord {
        private final String tokenId;
        private final int expireTime;

        public TokenRecord(String tokenId, int expireTime) {
            this.tokenId = tokenId;
            this.expireTime = expireTime;
        }
    }
}

/*
 * Your AuthenticationManager object will be instantiated and called as such:
 * AuthenticationManager obj = new AuthenticationManager(timeToLive);
 * obj.generate(tokenId,currentTime);
 * obj.renew(tokenId,currentTime);
 * int param_3 = obj.countUnexpiredTokens(currentTime);
 */