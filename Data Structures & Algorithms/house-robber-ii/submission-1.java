class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0],nums[1]);

        return Math.max(roundrob(nums,1, n-1), roundrob(nums,0,n-2));
        
    }

    int roundrob(int[] nums, int s, int n) {
       int prev2= 0;
       int prev1=0;
       
       for(int i=s;i<=n;i++) {
        int current = Math.max(nums[i]+prev2, prev1);
        prev2 = prev1;
        prev1 = current;
       }
       return prev1;
    }
}
