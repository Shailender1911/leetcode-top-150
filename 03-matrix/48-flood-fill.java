/**
 * Problem 48: Flood Fill
 *
 * Given an image represented by a 2D grid of colors, start at (sr, sc) and replace all connected
 * pixels of the starting color with a new color.
 *
 * Approach:
 * 1. Perform DFS/BFS from the starting cell.
 * 2. Only visit cells with the original color and recolor them.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n) recursion stack or queue in worst case.
 */

public class FloodFill {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int original = image[sr][sc];
        if (original == newColor) {
            return image;
        }
        dfs(image, sr, sc, original, newColor);
        return image;
    }

    private void dfs(int[][] image, int row, int col, int original, int newColor) {
        if (row < 0 || row >= image.length || col < 0 || col >= image[0].length) {
            return;
        }
        if (image[row][col] != original) {
            return;
        }

        image[row][col] = newColor;
        for (int[] dir : DIRECTIONS) {
            dfs(image, row + dir[0], col + dir[1], original, newColor);
        }
    }

    public static void main(String[] args) {
        FloodFill solution = new FloodFill();
        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };
        int[][] filled = solution.floodFill(image, 1, 1, 2);
        // filled matrix now has the connected region colored with 2.
    }
}
