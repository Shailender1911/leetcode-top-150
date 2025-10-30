/**
 * Problem 76: Serialize and Deserialize Binary Tree
 *
 * Design an algorithm to serialize and deserialize a binary tree.
 *
 * Approach:
 * 1. Use BFS with a queue to serialize, appending values or "#" for nulls separated by commas.
 * 2. For deserialization, split the string and rebuild the tree using a queue.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class SerializeAndDeserializeBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    private static final String NULL_SYMBOL = "#";
    private static final String SEPARATOR = ",";

    public String serialize(TreeNode root) {
        if (root == null) {
            return NULL_SYMBOL;
        }
        StringBuilder sb = new StringBuilder();
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                sb.append(NULL_SYMBOL).append(SEPARATOR);
                continue;
            }
            sb.append(node.val).append(SEPARATOR);
            queue.offer(node.left);
            queue.offer(node.right);
        }
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data.equals(NULL_SYMBOL)) {
            return null;
        }
        String[] nodes = data.split(SEPARATOR);
        TreeNode root = new TreeNode(Integer.parseInt(nodes[0]));
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int index = 1;
        while (!queue.isEmpty() && index < nodes.length) {
            TreeNode parent = queue.poll();
            String leftVal = nodes[index++];
            if (!leftVal.equals(NULL_SYMBOL) && !leftVal.isEmpty()) {
                TreeNode leftNode = new TreeNode(Integer.parseInt(leftVal));
                parent.left = leftNode;
                queue.offer(leftNode);
            }
            if (index < nodes.length) {
                String rightVal = nodes[index++];
                if (!rightVal.equals(NULL_SYMBOL) && !rightVal.isEmpty()) {
                    TreeNode rightNode = new TreeNode(Integer.parseInt(rightVal));
                    parent.right = rightNode;
                    queue.offer(rightNode);
                }
            }
        }
        return root;
    }
}
