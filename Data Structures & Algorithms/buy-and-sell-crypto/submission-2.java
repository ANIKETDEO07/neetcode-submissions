class Solution {
    public int maxProfit(int[] prices) {
         int profit=0;
         int maxprofit=0;
        //  int j;
        int minPrice = prices[0];
         for(int i=0; i<prices.length; i++){
             profit = prices[i] - minPrice;
             maxprofit = Math.max(maxprofit, profit);
             minPrice = Math.min(minPrice, prices[i]);


            }
         
         return maxprofit;
    }
}
