import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class LockingTree {
    private static final int UNLOCKED = -1;

    private final List<List<Integer>> children;
    private final int[] lockStatus;
    private final int[] parent;

    public LockingTree(int[] parent) {
        this.parent = parent.clone();
        this.lockStatus = new int[parent.length];
        Arrays.fill(lockStatus, UNLOCKED);
        this.children = new ArrayList<>();
        for (int i = 0; i < parent.length; i++) children.add(new ArrayList<>());
        for (int i = 0; i < parent.length; i++) {
            if (parent[i] != -1) children.get(parent[i]).add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (isLocked(num)) return false;
        lockStatus[num] = user;
        return true;
    }

    public boolean unlock(int num, int user) {
        if (lockStatus[num] != user) return false;
        lockStatus[num] = UNLOCKED;
        return true;
    }

    public boolean upgrade(int num, int user) {
        if (isLocked(num) || isAncestorLocked(num)) return false;
        boolean hasLockedDescendant = unlockDescendants(num);
        if (hasLockedDescendant) lockStatus[num] = user;
        return hasLockedDescendant;
    }

    private boolean isLocked(int num) {
        return lockStatus[num] != UNLOCKED;
    }

    private boolean isAncestorLocked(int num) {
        int cur = parent[num];
        while (cur != -1) {
            if (isLocked(cur)) return true;
            cur = parent[cur];
        }
        return false;
    }

    // Combines detection and unlock in one pass to avoid traversing descendants twice.
    private boolean unlockDescendants(int num) {
        boolean found = false;
        for (int child : children.get(num)) {
            if (isLocked(child)) {
                lockStatus[child] = UNLOCKED;
                found = true;
            }
            if (unlockDescendants(child)) found = true;
        }
        return found;
    }
}

/*
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */
