class Solution {
    public int numDistinct(String s, String t) {

        int m = s.length();
        int n = t.length();

         // dp[i][j] = number of ways to form the first j chars of t
        //            as a subsequence of the first i chars of s
        int[][] dp = new int[m+1][n+1];

        // base case: the empty string t can be formed from any prefix of s
        // in exactly 1 way (pick nothing)
        for(int i=0;i<=m;i++) {
            dp[i][0] = 1;
        }
        
        // (dp[0][j] for j >= 1 stays 0: empty s can't form a non-empty t)
        for(int i=1;i<=m;i++) {

            for(int j=1;j<=n;j++) {
                 // option 1: skip s[i-1]. Ways = same as using only the first i-1 chars of s
                dp[i][j] = dp[i-1][j];

                // option 2: if s[i-1] matches t[j-1], we can also USE it to match t's last char.
                // Then the remaining t[0..j-2] must be formed from s[0..i-2]
                if(s.charAt(i-1) == t.charAt(j-1)) {
                    dp[i][j] += dp[i-1][j-1];
                }
            }
        }

        return dp[m][n];
    }
}

/*
 * ===================== DRY RUN =====================
 * s = "abbb", t = "ab"
 * m = 4, n = 2
 *
 * Base: dp[i][0] = 1 for all i (column 0 all 1s), row 0 otherwise 0
 *
 * i = 1 (s[0] = 'a')
 *   j = 1 (t[0] = 'a'): skip = dp[0][1] = 0; match -> += dp[0][0] = 1   => 1
 *   j = 2 (t[1] = 'b'): skip = dp[0][2] = 0; 'a' != 'b'                 => 0
 *
 * i = 2 (s[1] = 'b')
 *   j = 1 (t[0] = 'a'): skip = dp[1][1] = 1; 'b' != 'a'                 => 1
 *   j = 2 (t[1] = 'b'): skip = dp[1][2] = 0; match -> += dp[1][1] = 1   => 1
 *
 * i = 3 (s[2] = 'b')
 *   j = 1: skip = dp[2][1] = 1; no match                                => 1
 *   j = 2: skip = dp[2][2] = 1; match -> += dp[2][1] = 1                => 2
 *
 * i = 4 (s[3] = 'b')
 *   j = 1: skip = dp[3][1] = 1; no match                                => 1
 *   j = 2: skip = dp[3][2] = 2; match -> += dp[3][1] = 1                => 3
 *
 * Final table (rows = chars of s used, cols = chars of t matched):
 *
 *            j=0 ""   j=1 "a"   j=2 "ab"
 * i=0 ""       1         0         0
 * i=1 "a"      1         1         0
 * i=2 "ab"     1         1         1
 * i=3 "abb"    1         1         2
 * i=4 "abbb"   1         1         3   <- dp[m][n]
 *
 * Result: 3
 * The 3 ways to pick "ab" from "abbb": a + (1st b), a + (2nd b), a + (3rd b)
 *
 * ===================== COMPLEXITY =====================
 * Time:  O(m * n)
 * Space: O(m * n), reducible to O(n) with a 1D array iterating j from n down to 1
 *        (same "go backwards" trick as the subset sum problem), since row i
 *        only needs row i-1.
 * Note:  counts can grow large for long inputs; LeetCode guarantees the answer fits
 *        in an int, but in general use long (or mod) to be safe.
 */
