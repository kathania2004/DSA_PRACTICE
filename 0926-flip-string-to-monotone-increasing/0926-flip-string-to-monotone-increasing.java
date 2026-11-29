class Solution {
    int n;
    int[][] dp;
    public int minFlipsMonoIncr(String s) {
       n = s.length();
        dp = new int[n][2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(s, 0, 0);
    }

    private int solve(String s, int i, int prev) {
        if (i >= n) {
            return 0;
        }

        if (dp[i][prev] != -1) {
            return dp[i][prev];
        }

        int flip = Integer.MAX_VALUE;
        int not_flip = Integer.MAX_VALUE;

        if (i == 0) {
            if (prev == 0) {
                if (s.charAt(i) == '1') {
                    flip = 1 + solve(s, i + 1, 0);
                    not_flip = solve(s, i + 1, 1);
                } else {
                    not_flip = solve(s, i + 1, 0);
                    flip = 1 + solve(s, i + 1, 1);
                }
            }
        } else {
            if (prev == 1) {
                if (s.charAt(i) == '1') {
                    not_flip = solve(s, i + 1, 1);
                } else {
                    not_flip = 1 + solve(s, i + 1, 1);
                }
            } else {
                if (s.charAt(i) == '0') {
                    not_flip = solve(s, i + 1, 0);
                    flip = 1 + solve(s, i + 1, 1);
                } else {
                    flip = 1 + solve(s, i + 1, 0);
                    not_flip = solve(s, i + 1, 1);
                }
            }
        }

        return dp[i][prev] = Math.min(flip, not_flip);  
    }
}