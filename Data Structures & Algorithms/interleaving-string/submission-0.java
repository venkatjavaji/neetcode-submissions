class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {

        int m = s1.length();
        int n = s2.length();
        // lengths must match, otherwise s3 can't be built from s1 + s2
        if(m+n != s3.length()) return false;

         // dp[i][j] = true if first i chars of s1 and first j chars of s2
        //            can interleave to form the first (i + j) chars of s3
        boolean[][] dp = new boolean[m+1][n+1];

        // base case: using nothing from s1 and s2 forms the empty prefix of s3
        dp[0][0] = true;
        for(int i=1;i<=m;i++) {
             // first column: only s1 is used, so s1's prefix must equal s3's prefix
            dp[i][0] = dp[i-1][0] && s1.charAt(i-1) == s3.charAt(i-1);
        }

        for(int j=1;j<=n;j++) {
             // first row: only s2 is used, so s2's prefix must equal s3's prefix
            dp[0][j] = dp[0][j-1] && s2.charAt(j-1) == s3.charAt(j-1);
        }


        for(int i=1;i<=m;i++) {
            for(int j=1;j<=n;j++) {
                 // the last char of s3's prefix (index i + j - 1) came from either:
                //   s1 -> state came from above (dp[i-1][j]) and s1[i-1] == s3[i+j-1]
                //   s2 -> state came from left  (dp[i][j-1]) and s2[j-1] == s3[i+j-1]
                dp[i][j] = (dp[i-1][j] && s1.charAt(i-1) == s3.charAt(i+j-1)) 
                            ||
                            (dp[i][j-1] && s2.charAt(j-1) == s3.charAt(i+j-1));
            }
        }

        return dp[m][n];
        
    }
}


/*
 * ===================== DRY RUN =====================
 * s1 = "ab", s2 = "cd", s3 = "acbd"
 * m = 2, n = 2, m + n = 4 == s3.length() -> continue
 *
 * Rows = chars used from s1, columns = chars used from s2
 *
 * Base:
 *   dp[0][0] = T
 *
 * First column (only s1):
 *   dp[1][0] = dp[0][0] && s1[0]='a' == s3[0]='a'  -> T
 *   dp[2][0] = dp[1][0] && s1[1]='b' == s3[1]='c'  -> F
 *
 * First row (only s2):
 *   dp[0][1] = dp[0][0] && s2[0]='c' == s3[0]='a'  -> F
 *   dp[0][2] = dp[0][1] && ...                     -> F (previous is F)
 *
 * Inner cells (s3 index = i + j - 1):
 *   dp[1][1]: s3[1]='c'
 *     above dp[0][1]=F -> no
 *     left  dp[1][0]=T && s2[0]='c' == 'c' -> T            => T
 *
 *   dp[1][2]: s3[2]='b'
 *     above dp[0][2]=F -> no
 *     left  dp[1][1]=T && s2[1]='d' == 'b'? no             => F
 *
 *   dp[2][1]: s3[2]='b'
 *     above dp[1][1]=T && s1[1]='b' == 'b' -> T            => T
 *
 *   dp[2][2]: s3[3]='d'
 *     above dp[1][2]=F -> no
 *     left  dp[2][1]=T && s2[1]='d' == 'd' -> T            => T
 *
 * Final table (T = true, F = false):
 *
 *          j=0 ""   j=1 "c"   j=2 "cd"
 * i=0 ""     T         F          F
 * i=1 "a"    T         T          F
 * i=2 "ab"   F         T          T   <- dp[m][n]
 *
 * Result: true
 * Path: (0,0) -a-> (1,0) -c-> (1,1) -b-> (2,1) -d-> (2,2)
 *       down = took from s1, right = took from s2  => "a" "c" "b" "d"
 *
 * ===================== QUICK FALSE CASE =====================
 * s1 = "ab", s2 = "cd", s3 = "abdc"  (order of s2's chars is broken)
 * dp[2][1] = T  (a, b from s1, then 'c'? s3[2]='d' != 'c')  -> F actually
 * dp[2][2]: needs s3[3]='c' to equal s2[1]='d' -> F, or from above F -> F
 * Result: false
 *
 * ===================== COMPLEXITY =====================
 * Time:  O(m * n)
 * Space: O(m * n), reducible to O(n) with a single row since dp[i][j]
 *        only depends on dp[i-1][j] (above) and dp[i][j-1] (left)
 */
