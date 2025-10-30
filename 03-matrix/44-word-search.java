/**
 * Problem 44: Word Search
 *
 * Given an m x n board and a word, determine if the word exists in the grid.
 * Words can be constructed from letters of sequentially adjacent cells (horizontally or vertically),
 * and the same cell may not be used more than once.
 *
 * Approach:
 * 1. Iterate over every cell as a potential starting point.
 * 2. Use DFS backtracking to explore neighbors while matching characters.
 * 3. Mark cells as visited during exploration and backtrack afterward.
 *
 * Time Complexity: O(m * n * 4^k) where k is the word length.
 * Space Complexity: O(k) recursion stack + O(1) for in-place marking.
 */

public class WordSearch {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0 || word == null) {
            return false;
        }

        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int row, int col, int index) {
        if (index == word.length()) {
            return true;
        }
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        if (board[row][col] != word.charAt(index)) {
            return false;
        }

        char temp = board[row][col];
        board[row][col] = '#'; // mark visited

        for (int[] dir : DIRECTIONS) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            if (dfs(board, word, newRow, newCol, index + 1)) {
                board[row][col] = temp;
                return true;
            }
        }

        board[row][col] = temp; // backtrack
        return false;
    }

    public static void main(String[] args) {
        WordSearch solution = new WordSearch();
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println(solution.exist(board, "ABCCED")); // true
        System.out.println(solution.exist(board, "SEE"));    // true
        System.out.println(solution.exist(board, "ABCB"));   // false
    }
}
