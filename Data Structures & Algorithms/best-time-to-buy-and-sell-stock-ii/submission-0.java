class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        for(int i = 1 ; i < prices.length ; i++){
            int last = prices[i-1];
            if(last <prices[i] ){
                profit += prices[i] - last;
            }
        }
        return profit;
    }
}