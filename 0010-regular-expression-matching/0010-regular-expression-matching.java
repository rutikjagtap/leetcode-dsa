class Solution {
    Boolean[][] dp;
    public boolean isMatch(String s, String p) {
        dp = new Boolean[s.length() + 1][p.length() + 1];
        return helper(s, p, 0, 0);
    }
    private boolean helper(String s, String p, int i, int j) {
        if (j == p.length()) {
            return i == s.length();
        }
        boolean firstMatch = (i < s.length()) && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');
        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            boolean skip = helper(s, p, i, j + 2);
            boolean use = firstMatch && helper(s, p, i + 1, j);
            return dp[i][j] = skip || use;
        }
        if (firstMatch) {
            return dp[i][j] = helper(s, p, i + 1, j + 1);
        }
        return dp[i][j] = false;
    }
}