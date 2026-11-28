class Solution {
    public int maxProduct(int[] nums) {

        int lp = 1;
        int rp = 1;
        int len = nums.length;
        int max = nums[0];
        for(int i=0;i<len;i++) {
            if(lp == 0) lp =1;
            if(rp == 0) rp =1;
            lp *= nums[i];
            rp *= nums[len - 1 - i];
            max = Math.max(max, Math.max(lp,rp));
        }
        return max;
    }
}
