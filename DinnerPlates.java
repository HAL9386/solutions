import java.util.*;

class DinnerPlates {
    private final List<Deque<Integer>> plates = new ArrayList<>();
    private final TreeSet<Integer> notFullPlateIndices = new TreeSet<>();
    private final TreeSet<Integer> notEmptyPlateIndices = new TreeSet<>();
    private final int capacity;

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
        notFullPlateIndices.add(0);
    }

    public void push(int val) {
        int targetIndex = ensurePushTargetIndex();
        Deque<Integer> plateStack = plates.get(targetIndex);
        plateStack.push(val);
        afterPush(targetIndex, plateStack);
    }

    public int pop() {
        if (notEmptyPlateIndices.isEmpty()) {
            return -1;
        }
        return popAtStack(notEmptyPlateIndices.last());
    }

    public int popAtStack(int index) {
        if (index >= plates.size()) {
            return -1;
        }
        Deque<Integer> plateStack = plates.get(index);
        if (plateStack.isEmpty()) {
            return -1;
        }
        int ret = plateStack.pop();
        afterPop(index, plateStack);
        return ret;
    }

    private int ensurePushTargetIndex() {
        if (notFullPlateIndices.isEmpty()) {
            notFullPlateIndices.add(plates.size());
        }
        int targetIndex = notFullPlateIndices.first();
        while (plates.size() <= targetIndex) {
            plates.add(new ArrayDeque<>());
        }
        return targetIndex;
    }

    private void afterPush(int index, Deque<Integer> plateStack) {
        notEmptyPlateIndices.add(index);
        if (plateStack.size() == capacity) {
            notFullPlateIndices.remove(index);
        }
    }

    private void afterPop(int index, Deque<Integer> plateStack) {
        notFullPlateIndices.add(index);
        if (plateStack.isEmpty()) {
            notEmptyPlateIndices.remove(index);
        } else {
            notEmptyPlateIndices.add(index);
        }
    }
}

/*
 * Your DinnerPlates object will be instantiated and called as such:
 * DinnerPlates obj = new DinnerPlates(capacity);
 * obj.push(val);
 * int param_2 = obj.pop();
 * int param_3 = obj.popAtStack(index);
 */