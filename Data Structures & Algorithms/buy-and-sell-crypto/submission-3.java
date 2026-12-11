class Solution {
    public int maxProfit(int[] prices) {

        //only allowed to buy once and sell once

        int max_profit = 0;
        int buy = prices[0];

        for(int i=1;i<prices.length;i++) {
            if(buy<prices[i]) {
                max_profit = Math.max(max_profit, prices[i]-buy);
            } else {
                buy = prices[i];
            }

        }
        return max_profit;
        
    }
}
