class Solution {


    boolean solve(int[] piles, int h, int k){
      long cnt = 0;
      for(int i = 0 ; i < piles.length;i++){
        cnt +=(long)Math.ceil((double)piles[i]/k);
      
    }
      return cnt<= h;  
     }
    public int minEatingSpeed(int[] piles, int h) {


      int r = Integer.MAX_VALUE;
      int l = 0;
    //   for(int i = 0 ; i < piles.length ; i++){
    //        l=Math.min(l,piles[i]);
    //        r=Math.max(r,piles[i]);
    //   }

      int ans = 0;
      while(r>=l){
        int mid = l+(r-l)/2;
       if(solve(piles,h,mid)){
        
        r = mid-1;
       }
       else{
        
        l = mid+1;
        ans =l;
       }
      } 

      return ans; 
    }
}
