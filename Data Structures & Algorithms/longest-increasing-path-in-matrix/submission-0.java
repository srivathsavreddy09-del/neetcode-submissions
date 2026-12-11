class Solution {

    int[][] dp;
    int[] dr = {1, -1, 0, 0};
    int[] dc = {0, 0, 1, -1};

    public int longestIncreasingPath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        dp = new int[m][n];

        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans = Math.max(ans, solve(matrix, i, j));
            }
        }

        return ans;
    }

    int solve(int[][] mat, int r, int c) {

        if (dp[r][c] != 0)
            return dp[r][c];

        dp[r][c] = 1;

        for (int k = 0; k < 4; k++) {

            int nr = r + dr[k];
            int nc = c + dc[k];

            if (nr >= 0 && nr < mat.length &&
                nc >= 0 && nc < mat[0].length &&
                mat[nr][nc] > mat[r][c]) {

                dp[r][c] = Math.max(
                    dp[r][c],
                    1 + solve(mat, nr, nc)
                );
            }
        }

        return dp[r][c];
    }
}