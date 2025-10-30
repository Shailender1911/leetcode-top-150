/**
 * Problem 77: Construct Binary Tree from Preorder and Inorder Traversal
 *
 * Given preorder and inorder traversal arrays, build the binary tree.
 *
 * Approach:
 * 1. Use preorder to pick root nodes sequentially.
 * 2. Use hashmap to find root index in inorder, partitioning left/right subtrees.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class ConstructBinaryTreeFromPreorderAndInorder {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    private int preorderIndex;
    private Map<Integer, Integer> inorderMap;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        preorderIndex = 0;
        inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int left, int right) {
        if (left > right) {
            return null;
        }
        int rootVal = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootVal);
        int inorderIdx = inorderMap.get(rootVal);
        root.left = build(preorder, left, inorderIdx - 1);
        root.right = build(preorder, inorderIdx + 1, right);
        return root;
    }
}
