import java.util.ArrayDeque;
import java.util.Deque;

class CustomStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final int capacity;
    private final int[] diff;

    public CustomStack(int maxSize) {
        this.capacity = maxSize;
        this.diff = new int[capacity];
    }

    public void push(int x) {
        if (stack.size() < capacity) {
            stack.push(x);
        }
    }

    public int pop() {
        if (stack.isEmpty()) {
            return -1;
        }
        int currValIndex = stack.size() - 1;
        int diffVal = diff[currValIndex];
        if (currValIndex > 0) {
            diff[currValIndex - 1] += diffVal;
        }
        diff[currValIndex] = 0;
        return stack.pop() + diffVal;
    }

    public void increment(int k, int val) {
        k = Math.min(k, stack.size());
        if (k > 0) {
            diff[k - 1] += val;
        }
    }
}

/*
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */