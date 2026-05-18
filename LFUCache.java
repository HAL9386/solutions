import java.util.HashMap;
import java.util.Map;

class LFUCache {
    private final Map<Integer, Entry> entriesByKey = new HashMap<>();
    private final Map<Integer, FrequencyList> listsByFrequency = new HashMap<>();
    private final int capacity;
    private int minFrequency = 0;

    public LFUCache(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be non-negative");
        }
        this.capacity = capacity;
    }

    public int get(int key) {
        Entry entry = findEntry(key);
        if (entry == null) {
            return -1;
        }
        recordAccess(entry);
        return entry.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        Entry entry = findEntry(key);
        if (entry != null) {
            updateExistingEntry(entry, value);
            return;
        }

        evictLeastValuableEntryIfNeeded();
        insertNewEntry(key, value);
    }

    private Entry findEntry(int key) {
        return entriesByKey.get(key);
    }

    private void updateExistingEntry(Entry entry, int newValue) {
        entry.value = newValue;
        // In this LFU protocol, overwriting an existing key counts as an access.
        recordAccess(entry);
    }

    private void insertNewEntry(int key, int value) {
        Entry entry = new Entry(key, value);
        entriesByKey.put(key, entry);
        addToFrequencyList(entry, 1);
        minFrequency = 1;
    }

    // This method is only used on the insertion path.
    // If eviction empties the current min-frequency bucket,
    // insertNewEntry() will immediately reset minFrequency to 1.
    private void evictLeastValuableEntryIfNeeded() {
        if (entriesByKey.size() < capacity) {
            return;
        }

        FrequencyList leastFrequentlyUsedList = listsByFrequency.get(minFrequency);
        Entry victim = leastFrequentlyUsedList.removeLeastRecentlyUsed();
        entriesByKey.remove(victim.key);
        if (leastFrequentlyUsedList.isEmpty()) {
            listsByFrequency.remove(minFrequency);
        }
    }

    private void recordAccess(Entry entry) {
        int currentFrequency = entry.frequency;
        boolean removedLastEntryAtFrequency = removeFromFrequencyList(entry);
        if (removedLastEntryAtFrequency && minFrequency == currentFrequency) {
            minFrequency++;
        }

        addToFrequencyList(entry, currentFrequency + 1);
    }

    private boolean removeFromFrequencyList(Entry entry) {
        FrequencyList currentList = listsByFrequency.get(entry.frequency);
        currentList.remove(entry);
        if (!currentList.isEmpty()) {
            return false;
        }

        listsByFrequency.remove(entry.frequency);
        return true;
    }

    private void addToFrequencyList(Entry entry, int frequency) {
        entry.frequency = frequency;
        getOrCreateList(frequency).addMostRecent(entry);
    }

    private FrequencyList getOrCreateList(int frequency) {
        return listsByFrequency.computeIfAbsent(frequency, ignored -> new FrequencyList());
    }

    private static final class Entry {
        private final int key;
        private int value;
        private int frequency = 1;
        private Entry previous;
        private Entry next;

        private Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final class FrequencyList {
        private final Entry head = new Entry(0, 0);
        private final Entry tail = new Entry(0, 0);
        private int size = 0;

        private FrequencyList() {
            head.next = tail;
            tail.previous = head;
        }

        private void addMostRecent(Entry entry) {
            entry.next = head.next;
            entry.previous = head;
            head.next.previous = entry;
            head.next = entry;
            size++;
        }

        private void remove(Entry entry) {
            entry.previous.next = entry.next;
            entry.next.previous = entry.previous;
            entry.previous = null;
            entry.next = null;
            size--;
        }

        private Entry removeLeastRecentlyUsed() {
            Entry leastRecentlyUsed = tail.previous;
            remove(leastRecentlyUsed);
            return leastRecentlyUsed;
        }

        private boolean isEmpty() {
            return size == 0;
        }
    }
}

/*
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
