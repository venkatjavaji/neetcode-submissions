class Solution {
    public int lengthOfLIS(int[] nums) {

        // lis[i] = length of the longest increasing subsequence that ENDS at index i
        // (nums[i] must be the last element of that subsequence).
        //
        // For each i, look at every earlier j:
        //   if nums[j] < nums[i], nums[i] can extend the best subsequence ending at j
        //   -> candidate length = lis[j] + 1
        //
        // ---------------- DRY RUN ----------------
        // nums = [10, 9, 2, 5, 3, 7, 101, 18]
        // start: lis = [1, 1, 1, 1, 1, 1, 1, 1]
        //
        // i=1 (9)   : no earlier value < 9                   -> lis[1] = 1
        // i=2 (2)   : no earlier value < 2                   -> lis[2] = 1
        // i=3 (5)   : j=2 (2<5)  -> lis[2]+1 = 2             -> lis[3] = 2
        // i=4 (3)   : j=2 (2<3)  -> lis[2]+1 = 2             -> lis[4] = 2
        // i=5 (7)   : j=2 -> 2, j=3 (5<7) -> 3, j=4 (3<7) -> 3
        //                                                    -> lis[5] = 3
        // i=6 (101) : best is j=5 (7<101) -> lis[5]+1 = 4    -> lis[6] = 4
        // i=7 (18)  : best is j=5 (7<18)  -> lis[5]+1 = 4    -> lis[7] = 4
        //             (j=6: 101 < 18 fails, can't extend)
        //
        // final: lis = [1, 1, 1, 2, 2, 3, 4, 4]  -> maxLen = 4
        // chains: 2,5,7,101  or  2,5,7,18
        // ------------------------------------------

        int n = nums.length;

        int[] lis = new int[n];

        // Every element alone is a subsequence of length 1 (the base case).
        Arrays.fill(lis, 1);

        // Answer is the max over ALL lis[i], not lis[n-1],
        // because the best subsequence can end at any index.
        // e.g. [1, 2, 3, 0] -> lis[3] = 1 but the answer is 3.
        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {

                // Strictly increasing: equal values can't extend each other.
                if (nums[j] < nums[i]) {
                    // Keep the best chain found so far for i.
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
            // Track the global best after finalizing lis[i].
            maxLen = Math.max(maxLen, lis[i]);
        }

        return maxLen;
    }
}

// Complexity: O(n^2) time, O(n) space
// Optimization: O(n log n) using a "tails" array + binary search (patience sorting).
// Note: if n could be 0, this returns 1 (and the loop is skipped); LeetCode guarantees n >= 1.