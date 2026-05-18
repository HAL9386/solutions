class SkipList {
    private static final int MAX_LEVEL = 16;
    private static final double P = 0.5;

    static class Node {
        int val;
        Node[] forward;

        Node(int val, int level) {
            this.val = val;
            this.forward = new Node[level];
        }
    }

    private final Node sentinel;

    public SkipList() {
        this.sentinel = new Node(-1, MAX_LEVEL);
    }

    public boolean search(int target) {
        Node[] predecessors = findPredecessors(target);
        return isTarget(nodeAfter(predecessors[0]), target);
    }

    public void add(int num) {
        Node[] predecessors = findPredecessors(num);
        Node newNode = new Node(num, randomLevel());
        linkAfterPredecessors(predecessors, newNode);
    }

    public boolean erase(int num) {
        Node[] predecessors = findPredecessors(num);
        Node candidate = nodeAfter(predecessors[0]);
        if (!isTarget(candidate, num)) {
            return false;
        }
        unlinkFromPredecessors(predecessors, candidate);
        return true;
    }

    private Node[] findPredecessors(int target) {
        Node[] predecessors = new Node[MAX_LEVEL];
        Node curr = sentinel;
        for (int level = MAX_LEVEL - 1; level >= 0; level--) {
            while (curr.forward[level] != null && curr.forward[level].val < target) {
                curr = curr.forward[level];
            }
            predecessors[level] = curr;
        }
        return predecessors;
    }

    private void linkAfterPredecessors(Node[] predecessors, Node newNode) {
        for (int level = 0; level < newNode.forward.length; level++) {
            newNode.forward[level] = predecessors[level].forward[level];
            predecessors[level].forward[level] = newNode;
        }
    }

    private void unlinkFromPredecessors(Node[] predecessors, Node target) {
        for (int level = 0; level < MAX_LEVEL; level++) {
            if (predecessors[level].forward[level] != target) {
                break;
            }
            predecessors[level].forward[level] = target.forward[level];
        }
    }

    private Node nodeAfter(Node node) {
        return node.forward[0];
    }

    private boolean isTarget(Node node, int target) {
        return node != null && node.val == target;
    }

    private int randomLevel() {
        int level = 1;
        while (Math.random() < P && level < MAX_LEVEL) {
            level++;
        }
        return level;
    }
}