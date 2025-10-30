/**
 * Problem 65: The Celebrity Problem
 *
 * In a party of N people, a celebrity is someone who is known by everyone but knows nobody.
 * Given a knows(a, b) API, determine if there is a celebrity.
 *
 * Approach:
 * 1. Use elimination: start with two pointers and eliminate non-celebrities.
 * 2. Verify the candidate by ensuring they are known by everyone and know nobody.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class TheCelebrityProblem {
    private final boolean[][] knowsMatrix;

    public TheCelebrityProblem(boolean[][] knowsMatrix) {
        this.knowsMatrix = knowsMatrix;
    }

    private boolean knows(int a, int b) {
        return knowsMatrix[a][b];
    }

    public int findCelebrity(int n) {
        int candidate = 0;
        for (int i = 1; i < n; i++) {
            if (knows(candidate, i)) {
                candidate = i;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i == candidate) continue;
            if (knows(candidate, i) || !knows(i, candidate)) {
                return -1;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        boolean[][] party = {
            {false, true, true},
            {false, false, true},
            {false, false, false}
        };
        TheCelebrityProblem solution = new TheCelebrityProblem(party);
        System.out.println(solution.findCelebrity(3)); // 2
    }
}
