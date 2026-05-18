import java.util.ArrayDeque;
import java.util.Queue;
import java.util.TreeMap;

class MKAverage {
    private final Queue<Integer> stream = new ArrayDeque<>();
    private final int m;
    private final int k;
    private final MultiSet low = new MultiSet();
    private final MultiSet mid = new MultiSet();
    private final MultiSet high = new MultiSet();
    private long midSum = 0;

    private static class MultiSet {
        private final TreeMap<Integer, Integer> counts = new TreeMap<>();
        private int size = 0;

        public void add(int value) {
            counts.merge(value, 1, Integer::sum);
            size++;
        }

        public void remove(int value) {
            Integer count = counts.get(value);
            if (count == null) {
                return;
            }
            if (count == 1) {
                counts.remove(value);
                size--;
                return;
            }
            counts.put(value, count - 1);
            size--;
        }

        public int first() {
            return counts.firstKey();
        }

        public int last() {
            return counts.lastKey();
        }

        public int pollFirst() {
            int value = first();
            remove(value);
            return value;
        }

        public int pollLast() {
            int value = last();
            remove(value);
            return value;
        }

        public boolean contains(int value) {
            return counts.containsKey(value);
        }

        public int size() {
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }
    }

    public MKAverage(int m, int k) {
        this.m = m;
        this.k = k;
    }

    public void addElement(int num) {
        stream.offer(num);
        addToBucket(num);
        if (stream.size() > m) {
            removeFromBucket(stream.poll());
        }
        rebalance();
    }

    public int calculateMKAverage() {
        if (stream.size() < m) {
            return -1;
        }
        return (int) (midSum / (m - 2 * k));
    }

    private void addToBucket(int num) {
        if (low.isEmpty() || num <= low.last()) {
            low.add(num);
            return;
        }
        if (high.isEmpty() || num >= high.first()) {
            high.add(num);
            return;
        }
        mid.add(num);
        midSum += num;
    }

    private void removeFromBucket(int num) {
        if (!low.isEmpty() && low.contains(num)) {
            low.remove(num);
            return;
        }
        if (!high.isEmpty() && high.contains(num)) {
            high.remove(num);
            return;
        }
        mid.remove(num);
        midSum -= num;
    }

    private void rebalance() {
        int totalSize = stream.size();
        int targetLowSize = Math.min(k, totalSize);
        int targetHighSize = Math.min(k, totalSize - targetLowSize);

        while (low.size() > targetLowSize) {
            moveLowToMid();
        }
        while (high.size() > targetHighSize) {
            moveHighToMid();
        }
        while (low.size() < targetLowSize && !mid.isEmpty()) {
            moveMidToLow();
        }
        while (high.size() < targetHighSize && !mid.isEmpty()) {
            moveMidToHigh();
        }
        while (low.size() < targetLowSize && !high.isEmpty()) {
            low.add(high.pollFirst());
        }
        while (high.size() < targetHighSize && !low.isEmpty()) {
            high.add(low.pollLast());
        }
    }

    private void moveLowToMid() {
        int value = low.pollLast();
        mid.add(value);
        midSum += value;
    }

    private void moveHighToMid() {
        int value = high.pollFirst();
        mid.add(value);
        midSum += value;
    }

    private void moveMidToLow() {
        int value = mid.pollFirst();
        midSum -= value;
        low.add(value);
    }

    private void moveMidToHigh() {
        int value = mid.pollLast();
        midSum -= value;
        high.add(value);
    }
}

/*
 * Your MKAverage object will be instantiated and called as such:
 * MKAverage obj = new MKAverage(m, k);
 * obj.addElement(num);
 * int param_2 = obj.calculateMKAverage();
 */