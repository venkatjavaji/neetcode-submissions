class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        // Convert list to set so each word lookup is O(1) instead of O(L) scan.
        Set<String> wordSet = new HashSet<>(wordDict);

        int n = s.length();

        // dp[i] = true if the first i characters of s can be split into dictionary words
        boolean[] dp = new boolean[n + 1];

        // Empty prefix = "finished perfectly" (same idea as Decode Ways dp[0] = 1).
        // Lets a word that starts at index 0 count, e.g. "leet" in "leetcode".
        dp[0] = true;

        for (int i = 1; i <= n; i++) {

            // Try every split point j: s[0..j) + s[j..i)
            //   dp[j]                    -> the left part is already breakable
            //   wordSet.contains(s[j,i)) -> the last chunk is a valid word
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // one valid split is enough, stop early
                }
            }
        }

        // true if the entire string can be segmented
        return dp[n];
    }
}

// Complexity: O(n^2) splits * O(n) substring/hash cost = O(n^3) worst case
//             (substring creation + hashing is O(length)). Space: O(n + total dict size).
// Optimization: limit j to the max word length in the dictionary, so each i
//               only looks back maxLen characters -> about O(n * maxLen * maxLen).