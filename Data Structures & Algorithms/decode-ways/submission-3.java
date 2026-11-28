class Solution {
    public int numDecodings(String s) {

        // dp[i] = number of ways to decode the first i characters of s
    
        // Each position can be "eaten" in two ways:
        //   1) as a single digit  (valid: '1'-'9')
        //   2) as a two-digit pair (valid: "10"-"26")
        // dp[i] = (ways via 1-digit bite) + (ways via 2-digit bite)

        int n = s.length();
        int[] dp = new int[n + 1];

        // Empty prefix = "finished perfectly" = exactly 1 way.
        // Needed so a 2-digit bite that eats the whole prefix (e.g. "12", "10")
        // counts as a completed decoding.
        dp[0] = 1;

        // First char alone: '0' is a dead end (no letter maps to 0), else 1 way.
        dp[1] = s.charAt(0) != '0' ? 1 : 0;

        for (int i = 2; i <= n; i++) {

            // last single digit: s[i-1]
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            // last two digits: s[i-2..i-1]
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));

            // 1-digit bite: valid only for 1-9. A lone '0' adds nothing (stuck).
            // Inherit all the ways to decode the prefix before this digit.
            if (oneDigit >= 1) dp[i] += dp[i - 1];

            // 2-digit bite: valid only for 10-26.
            // This also rejects "00"-"09" (leading zero) and 27+ (no letter).
            // Inherit all the ways to decode the prefix before this pair.
            if (twoDigit >= 10 && twoDigit <= 26) dp[i] += dp[i - 2];
        }

        // dp[n] = ways to decode the entire string; 0 means undecodable (e.g. "100", "0")
        return dp[n];
    }
}

// Complexity: O(n) time, O(n) space
// Optimization: dp[i] only depends on dp[i-1] and dp[i-2], so it can be
// reduced to two variables for O(1) space.
