class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int l = 0;
        int r = 0 ;
        while(r<prices.length){
            if(prices[l]>prices[r]){
                l++;
            }
            else{
                ans=Math.max(ans,prices[r]-prices[l]);
                r++;
            }
        }
        return ans;
    }
}
