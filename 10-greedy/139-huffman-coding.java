/**
 * Problem 139: Huffman Coding
 *
 * Build Huffman tree and generate codes for characters given frequencies.
 *
 * Approach:
 * 1. Use min-heap to repeatedly combine two lowest frequency nodes.
 * 2. Perform DFS on resulting tree to assign 0/1 codes.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */

import java.util.*;

public class HuffmanCoding {
    static class Node {
        char ch;
        int freq;
        Node left;
        Node right;
        Node(char ch, int freq) { this.ch = ch; this.freq = freq; }
        Node(int freq, Node left, Node right) { this.ch = '\0'; this.freq = freq; this.left = left; this.right = right; }
    }

    public Map<Character, String> buildHuffmanCodes(char[] chars, int[] freq) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.freq));
        for (int i = 0; i < chars.length; i++) {
            pq.offer(new Node(chars[i], freq[i]));
        }
        while (pq.size() > 1) {
            Node a = pq.poll();
            Node b = pq.poll();
            pq.offer(new Node(a.freq + b.freq, a, b));
        }
        Node root = pq.poll();
        Map<Character, String> codes = new HashMap<>();
        buildCodes(root, "", codes);
        return codes;
    }

    private void buildCodes(Node node, String code, Map<Character, String> codes) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            codes.put(node.ch, code.length() > 0 ? code : "0");
            return;
        }
        buildCodes(node.left, code + '0', codes);
        buildCodes(node.right, code + '1', codes);
    }
}
