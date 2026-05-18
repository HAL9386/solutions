package leetcode.p307;

/**
 * LeetCode 307. 区域和检索 - 数组可修改
 *
 * 需求：
 *   - update(index, val)：将 nums[index] 更新为 val
 *   - sumRange(left, right)：返回 nums[left..right] 的区间和
 *
 * 数据结构：线段树（数组实现）
 *   - tree[1] 是根节点，存储整个数组的区间和
 *   - 节点 i 的左子节点是 2i，右子节点是 2i+1
 *   - 叶子节点对应原数组的单个元素
 */
public class NumArray {

    private final int[] tree;
    private final int n;

    public NumArray(int[] nums) {
        this.n = nums.length;
        // 树的大小开 4n 保证空间足够（完全二叉树最坏情况）
        this.tree = new int[4 * n];
        build(nums, 1, 0, n - 1);
    }

    // 树结构寻址
    private int left(int node)  { return 2 * node; }
    private int right(int node) { return 2 * node + 1; }

    // 核心不变式：父节点 = 合并左右子节点
    private void pushUp(int node) {
        tree[node] = tree[left(node)] + tree[right(node)];
    }

    /**
     * 递归建树。
     *
     * @param nums     原始数组
     * @param node     当前节点在 tree[] 中的下标
     * @param start    当前节点负责的区间左端点（对应 nums 下标）
     * @param end      当前节点负责的区间右端点（对应 nums 下标）
     */
    private void build(int[] nums, int node, int start, int end) {
        if (start == end) {
            tree[node] = nums[start];
            return;
        }
        int mid = (start + end) / 2;
        build(nums, left(node), start, mid);
        build(nums, right(node), mid + 1, end);
        pushUp(node);
    }

    /**
     * 点更新：将 nums[idx] 改为 val，同步更新树中所有受影响的节点。
     */
    public void update(int idx, int val) {
        update(1, 0, n - 1, idx, val);
    }

    private void update(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        if (idx <= mid) {
            update(left(node), start, mid, idx, val);
        } else {
            update(right(node), mid + 1, end, idx, val);
        }
        pushUp(node);
    }

    /**
     * 区间查询：返回 nums[left..right] 的区间和。
     */
    public int sumRange(int left, int right) {
        return query(1, 0, n - 1, left, right);
    }

    /**
     * @param node  当前节点在 tree[] 中的下标
     * @param start 当前节点负责的区间左端点
     * @param end   当前节点负责的区间右端点
     * @param left  查询区间左端点
     * @param right 查询区间右端点
     * @return 查询区间内的元素之和
     */
    private int query(int node, int start, int end, int left, int right) {
        if (left > end || right < start) {
            return 0;
        }
        if (start >= left && end <= right) {
            return tree[node];
        }
        int mid = (start + end) / 2;
        return query(left(node), start, mid, left, right) + query(right(node), mid + 1, end, left, right);
    }
}
