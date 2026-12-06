class Solution {
    public int maxProfit(int[] prices) {
        // choose 2 indexes that represent the smallest left index with the largest right index

        int l = 0, r = 1;
        int maxProfit = 0;

        while (r < prices.length) {
            if(prices[l] < prices[r]){
                int profit = prices[r] - prices[l];
                maxProfit = maxProfit > profit ? maxProfit : profit;
            } else {
                l = r;
            }
            r++;
        }
        return maxProfit;
    }
}
