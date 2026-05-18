import java.util.*;
import java.util.stream.Collectors;

/*
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        List<TreeNode> levelOrder = toLevelOrderList(root);
        return formatAsLeetcodeNotation(levelOrder);
    }

    public TreeNode deserialize(String data) {
        List<String> tokens = parseTokes(data);
        if (tokens.isEmpty()) {
            return null;
        }
        return reconstructFromLevelOrder(tokens);
    }

    private List<TreeNode> toLevelOrderList(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<TreeNode> result = collectByBFS(root);
        trimTrailingNulls(result);
        return result;
    }

    private List<TreeNode> collectByBFS(TreeNode root) {
        if (root == null) {
            return Collections.emptyList();
        }
        List<TreeNode> result = new ArrayList<>();
        Deque<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        result.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                continue;
            }
            queue.offer(node.left);
            result.add(node.left);
            queue.offer(node.right);
            result.add(node.right);
        }
        return result;
    }

    private void trimTrailingNulls(List<TreeNode> list) {
        while (!list.isEmpty() && list.get(list.size() - 1) == null) {
            list.remove(list.size() - 1);
        }
    }

    private String formatAsLeetcodeNotation(List<TreeNode> list) {
        return list.stream()
                .map(node -> node == null ? "null" : String.valueOf(node.val))
                .collect(Collectors.joining(",", "[", "]"));
    }

    private List<String> parseTokes(String data) {
        if (data == null || data.equals("[]") || data.equals("null")) {
            return Collections.emptyList();
        }
        data = data.substring(1, data.length() - 1);
        if (data.isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.stream(data.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    private TreeNode reconstructFromLevelOrder(List<String> tokens) {
        TreeNode root = createNode(tokens.get(0));
        if (root == null) {
            return null;
        }
        Queue<TreeNode> parents = new ArrayDeque<>();
        parents.offer(root);
        int index = 1;
        while (!parents.isEmpty() && index < tokens.size()) {
            TreeNode parent = parents.poll();
            parent.left = createAndEnqueueIfValid(tokens, index++, parents);
            parent.right = createAndEnqueueIfValid(tokens, index++, parents);
        }
        return root;
    }

    private TreeNode createNode(String token) {
        return "null".equals(token) ? null : new TreeNode(Integer.parseInt(token));
    }

    private TreeNode createAndEnqueueIfValid(List<String> tokens, int index, Queue<TreeNode> parents) {
        if (index < tokens.size()) {
            TreeNode node = createNode(tokens.get(index));
            if (node != null) {
                parents.offer(node);
            }
            return node;
        }
        return null;
    }

    private static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }
}


// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));