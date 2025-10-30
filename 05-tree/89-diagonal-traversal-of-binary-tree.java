/**
 * Problem 89: Diagonal Traversal of Binary Tree
 *
 * Return nodes grouped by diagonals from top-right to bottom-left.
 *
 * Approach:
 * 1. Use queue to process nodes; push left child with diagonal+1, keep right child same diagonal.
 * 2. Store values by diagonal level using map.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class DiagonalTraversalOfBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    static class NodeDiagonal {
        TreeNode node;
        int diagonal;
        NodeDiagonal(TreeNode node, int diagonal) {
            this.node = node;
            this.diagonal = diagonal;
        }
    }

    public List<List<Integer>> diagonalTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Map<Integer, List<Integer>> map = new TreeMap<>();
        Deque<NodeDiagonal> queue = new ArrayDeque<>();
        queue.offer(new NodeDiagonal(root, 0));

        while (!queue.isEmpty()) {
            NodeDiagonal nd = queue.poll();
            map.computeIfAbsent(nd.diagonal, k -> new ArrayList<>()).add(nd.node.val);
            if (nd.node.left != null) {
                queue.offer(new NodeDiagonal(nd.node.left, nd.diagonal + 1));
            }
            if (nd.node.right != null) {
                queue.offer(new NodeDiagonal(nd.node.right, nd.diagonal));
            }
        }
        result.addAll(map.values());
        return result;
    }
}
