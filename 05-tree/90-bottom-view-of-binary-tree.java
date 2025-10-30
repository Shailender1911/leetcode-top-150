/**
 * Problem 90: Bottom View of Binary Tree
 *
 * Return the bottom view of a binary tree (nodes visible when tree is viewed from bottom).
 *
 * Approach:
 * 1. Perform BFS keeping track of horizontal distance (HD) from root.
 * 2. For each node, update map with node value at its HD; later nodes at same HD (lower level) overwrite.
 * 3. After traversal, output values sorted by HD.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class BottomViewOfBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    static class NodeInfo {
        TreeNode node;
        int hd;
        NodeInfo(TreeNode node, int hd) { this.node = node; this.hd = hd; }
    }

    public List<Integer> bottomView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) {
            return view;
        }
        Map<Integer, Integer> hdMap = new TreeMap<>();
        Deque<NodeInfo> queue = new ArrayDeque<>();
        queue.offer(new NodeInfo(root, 0));

        while (!queue.isEmpty()) {
            NodeInfo info = queue.poll();
            hdMap.put(info.hd, info.node.val);
            if (info.node.left != null) queue.offer(new NodeInfo(info.node.left, info.hd - 1));
            if (info.node.right != null) queue.offer(new NodeInfo(info.node.right, info.hd + 1));
        }
        view.addAll(hdMap.values());
        return view;
    }
}
