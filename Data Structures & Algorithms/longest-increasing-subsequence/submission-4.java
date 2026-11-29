class Solution {
    public int lengthOfLIS(int[] nums) {

        //longest increasing sub-sequence

        int n = nums.length;

        //initialise counter array to find the longest length
        int[] lis = new int[n];

        Arrays.fill(lis,1); //initialise with default with 1, since every number itself a counter...

        int maxLen = 1;
        for(int i=1;i<n;i++) {
            for(int j=0; j<i; j++) {
                //check if earlier number is less than current..
                if(nums[j]<nums[i]) {
                    lis[i] = Math.max(lis[i], lis[j]+1);
                }
            }
            maxLen = Math.max(maxLen, lis[i]);
        }
        return maxLen;
    }
}
