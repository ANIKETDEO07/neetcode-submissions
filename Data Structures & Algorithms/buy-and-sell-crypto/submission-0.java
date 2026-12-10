class Solution {
    public int maxProfit(int[] prices) {
         int profit=0;
         int maxprofit=0;
         int j;
         for(int i=0; i<prices.length-1; i++){
            j=i+1;
            while(j<prices.length){
                // if(prices[i]>prices[j]){
                if(prices[j]>prices[i]){
                    profit=prices[j]-prices[i];
                    maxprofit=Math.max(maxprofit,profit);
                // }
            }
                j++;

            }
         }
         return maxprofit;
    }
}
