package lazy_segment_tree;

/**
 * 带懒标记的线段树：支持区间加法 + 区间求和
 *
 * 懒标记语义：lazy[node] 表示"该节点的所有子孙叶子节点，还有 lazy[node] 这个增量没有被计入"
 * tree[node] 本身已经是正确的（含懒标记的贡献），但子节点还不知道。
 */
public class RangeAddSegTree {

    private final int[] tree;
    private final int[] lazy;
    private final int n;

    public RangeAddSegTree(int[] nums) {
        this.n = nums.length;
        this.tree = new int[4 * n];
        this.lazy = new int[4 * n];
        build(nums, 1, 0, n - 1);
    }

    private void build(int[] nums, int node, int start, int end) {
        if (start == end) {
            tree[node] = nums[start];
            return;
        }
        int mid = (start + end) / 2;
        build(nums, 2 * node, start, mid);
        build(nums, 2 * node + 1, mid + 1, end);
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    /**
     * 将懒标记从 node 下推给两个子节点。
     *
     * 调用时机：当我们需要递归进入子节点之前，必须先调用 pushDown，
     * 确保子节点的 tree[] 和 lazy[] 是最新的。
     *
     * @param node  当前节点
     * @param start 当前节点负责的区间左端点
     * @param end   当前节点负责的区间右端点
     * 提示：
     *   1. 如果 lazy[node] == 0，没有待下推的内容，直接返回
     *   2. 左子节点负责 [start, mid]，共 (mid - start + 1) 个元素
     *      tree[左子] += lazy[node] * 左子区间长度
     *      lazy[左子] += lazy[node]
     *   3. 右子节点同理
     *   4. 清空 lazy[node] = 0
     */
    private void pushDown(int node, int start, int end) {
        if (lazy[node] == 0) return;
        int mid = (start + end) / 2;
        tree[2 * node] += lazy[node] * (mid - start + 1);
        tree[2 * node + 1] += lazy[node] * (end - mid);
        lazy[2 * node] += lazy[node];
        lazy[2 * node + 1] += lazy[node];
        lazy[node] = 0;
    }

    /**
     * 区间加法：将 nums[l..r] 内所有元素加上 val。
     */
    public void rangeAdd(int l, int r, int val) {
        rangeAdd(1, 0, n - 1, l, r, val);
    }

    private void rangeAdd(int node, int start, int end, int l, int r, int val) {
        if (l > end || r < start) return;

        if (l <= start && end <= r) {
            // 完全覆盖：更新当前节点，记录懒标记，不往下走
            tree[node] += val * (end - start + 1);
            lazy[node] += val;
            return;
        }

        // 部分重叠：先下推，再递归左右子树，最后合并
        pushDown(node, start, end);
        int mid = (start + end) / 2;
        rangeAdd(2 * node, start, mid, l, r, val);
        rangeAdd(2 * node + 1, mid + 1, end, l, r, val);
        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    /**
     * 区间求和：返回 nums[l..r] 的和。
     */
    public int sumRange(int l, int r) {
        return query(1, 0, n - 1, l, r);
    }

    private int query(int node, int start, int end, int l, int r) {
        if (l > end || r < start) return 0;
        if (l <= start && end <= r) return tree[node];

        pushDown(node, start, end);
        int mid = (start + end) / 2;
        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }
}
