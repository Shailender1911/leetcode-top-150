/**
 * Problem 46: Number of Islands
 *
 * Given an m x n 2D binary grid representing a map of '1's (land) and '0's (water),
 * return the number of islands. An island is surrounded by water and is formed by connecting
 * adjacent lands horizontally or vertically.
 *
 * Approach:
 * 1. Iterate through each cell; upon finding land, start DFS to mark the entire island.
 * 2. Increment island count for each new DFS invocation.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n) in worst case recursion depth.
 */

public class NumberOfIslands {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length || col < 0 || col >= grid[0].length || grid[row][col] != '1') {
            return;
        }

        grid[row][col] = '0';
        for (int[] dir : DIRECTIONS) {
            dfs(grid, row + dir[0], col + dir[1]);
        }
    }

    public static void main(String[] args) {
        NumberOfIslands solution = new NumberOfIslands();
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(solution.numIslands(grid)); // 3
    }
}
