class Solution {
    public int maxProfit(int[] prices) {
        int best = 0; 
        int cheap = prices[0];
        for(int i = 1 ; i < prices.length ; i++){
            if(prices[i] < cheap){
                cheap = prices[i];
            }
            if(cheap < prices[i] && best < ( prices[i] - cheap )){
                best = prices[i] - cheap;
            }
        }
        return best;
    }
}
