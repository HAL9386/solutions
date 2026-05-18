import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private final Bucket root;
    private final Map<String, Bucket> keyToBucket;

    public AllOne() {
        root = new Bucket(0);
        root.prev = root;
        root.next = root;
        keyToBucket = new HashMap<>();
    }

    public void inc(String key) {
        Bucket current = keyToBucket.get(key);
        if (current == null) {
            Bucket target = getOrCreateBucketAfter(root, 1);
            addKeyToBucket(key, target);
            keyToBucket.put(key, target);
            return;
        }

        Bucket target = getOrCreateBucketAfter(current, current.count + 1);
        moveKey(key, current, target);
    }

    public void dec(String key) {
        Bucket current = keyToBucket.get(key);
        if (current.count == 1) {
            removeKeyFromBucket(key, current);
            keyToBucket.remove(key);
            return;
        }

        Bucket target = getOrCreateBucketBefore(current, current.count - 1);
        moveKey(key, current, target);
    }

    public String getMaxKey() {
        return isEmpty() ? "" : anyKey(root.prev);
    }

    public String getMinKey() {
        return isEmpty() ? "" : anyKey(root.next);
    }

    private Bucket getOrCreateBucketAfter(Bucket current, int targetCount) {
        Bucket next = current.next;
        if (next == root || next.count > targetCount) {
            return current.insertAfter(new Bucket(targetCount));
        }
        // Counts are strictly increasing, so the remaining case is next.count == targetCount.
        return next;
    }

    private Bucket getOrCreateBucketBefore(Bucket current, int targetCount) {
        Bucket prev = current.prev;
        if (prev == root || prev.count < targetCount) {
            return current.insertBefore(new Bucket(targetCount));
        }
        // Counts are strictly increasing, so the remaining case is prev.count == targetCount.
        return prev;
    }

    private void addKeyToBucket(String key, Bucket bucket) {
        bucket.keys.add(key);
    }

    private void moveKey(String key, Bucket from, Bucket to) {
        addKeyToBucket(key, to);
        removeKeyFromBucket(key, from);
        keyToBucket.put(key, to);
    }

    private void removeKeyFromBucket(String key, Bucket bucket) {
        bucket.keys.remove(key);
        if (bucket.keys.isEmpty()) {
            bucket.detach();
        }
    }

    private boolean isEmpty() {
        return root.next == root;
    }

    private String anyKey(Bucket bucket) {
        return bucket.keys.iterator().next();
    }

    private static class Bucket {
        private Bucket prev;
        private Bucket next;
        private final Set<String> keys;
        private final int count;

        private Bucket(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }

        private Bucket insertAfter(Bucket node) {
            node.prev = this;
            node.next = this.next;
            this.next.prev = node;
            this.next = node;
            return node;
        }

        private Bucket insertBefore(Bucket node) {
            return this.prev.insertAfter(node);
        }

        private void detach() {
            prev.next = next;
            next.prev = prev;
        }
    }
}
