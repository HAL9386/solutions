import java.util.ArrayDeque;
import java.util.Deque;

class FrontMiddleBackQueue {
    private final Deque<Integer> left = new ArrayDeque<>();
    private final Deque<Integer> right = new ArrayDeque<>();

    // Invariant: left.size() == right.size() || left.size() == right.size() + 1.
    // The middle element is always stored at the back of left.
    public void pushFront(int val) {
        left.offerFirst(val);
        rebalance();
    }

    public void pushMiddle(int val) {
        prepareForMiddleInsert();
        left.offerLast(val);
    }

    public void pushBack(int val) {
        right.offerLast(val);
        rebalance();
    }

    public int popFront() {
        if (isEmpty()) {
            return -1;
        }
        int removed = left.removeFirst();
        rebalance();
        return removed;
    }

    public int popMiddle() {
        if (isEmpty()) {
            return -1;
        }
        int removed = left.removeLast();
        rebalance();
        return removed;
    }

    public int popBack() {
        if (isEmpty()) {
            return -1;
        }
        int removed = right.isEmpty() ? left.removeLast() : right.removeLast();
        rebalance();
        return removed;
    }

    private boolean isEmpty() {
        return left.isEmpty();
    }

    private void prepareForMiddleInsert() {
        if (left.size() > right.size()) {
            right.offerFirst(left.removeLast());
        }
    }

    private void rebalance() {
        if (left.size() < right.size()) {
            left.offerLast(right.removeFirst());
        } else if (left.size() > right.size() + 1) {
            right.offerFirst(left.removeLast());
        }
    }
}

/*
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */