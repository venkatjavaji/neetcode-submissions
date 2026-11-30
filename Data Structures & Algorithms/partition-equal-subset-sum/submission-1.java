class Solution {
    public boolean canPartition(int[] nums) {

        // ---------------- DRY RUN: nums = [1, 5, 11, 5] ----------------
        // total_sum = 1 + 5 + 11 + 5 = 22 (even, so we continue)
        // target = 22 / 2 = 11  -> can some subset sum to exactly 11?
        // dp has indices 0..11, dp[0] = T, everything else F
        // ----------------------------------------------------------------

        int total_sum = 0;
        for (int num : nums) {
            total_sum += num;
        }

        // odd total can't split into two equal integer halves
        // (e.g. [1, 2, 3, 5] -> total 11 -> odd -> return false right here)
        if (total_sum % 2 != 0) return false;
        int target = total_sum / 2;

        // dp[i] = true if some subset of the numbers processed so far sums to exactly i
        boolean[] dp = new boolean[target + 1];

        // base case: empty subset sums to 0. Every other true is built from this seed.
        dp[0] = true;
        // reachable sums: {0}

        for (int num : nums) {

            // go from target DOWN to num so each num is used at most once
            // (i < num is skipped: num alone is already bigger than i, and i - num would be negative)
            for (int i = target; i >= num; i--) {
                // was (i - num) reachable BEFORE this num? then adding num makes i reachable
                if (dp[i - num]) {
                    dp[i] = true;
                }
            }

            // ---- num = 1 ----
            // i = 11..2: dp[i-1] is false (only dp[0] is true), nothing changes
            // i = 1:     dp[0] is T -> dp[1] = T
            // reachable sums: {0, 1}

            // ---- num = 5 ----
            // i = 11: dp[6] F | i = 10: dp[5] F | i = 9: dp[4] F | i = 8: dp[3] F | i = 7: dp[2] F
            // i = 6:  dp[1] T -> dp[6] = T
            // i = 5:  dp[0] T -> dp[5] = T
            // (going downward, dp[5] wasn't set yet when we checked i = 10, so this 5 isn't reused)
            // reachable sums: {0, 1, 5, 6}

            // ---- num = 11 ----
            // i = 11: dp[0] T -> dp[11] = T   <- target reached
            // early exit below returns true (subset {11}, other half {1, 5, 5})

            // early exit: a subset already sums to target, so the remaining numbers
            // must sum to target as well
            if (dp[target]) return true;
        }

        // never reached target (last 5 would not have been processed in this example)
        return dp[target];
    }
}