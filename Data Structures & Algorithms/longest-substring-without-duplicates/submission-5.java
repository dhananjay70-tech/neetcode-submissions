class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0 ;
        int l = 0 ;
        int r = 0 ;
        HashMap<Character,Integer>m = new HashMap<>();
        while(r<s.length()){       
            char ch = s.charAt(r);
            m.put(ch,m.getOrDefault(ch,0)+1);
          if(m.size()==r-l+1){
            ans = Math.max(ans,r-l+1);
          }
          else if(m.size()<r-l+1){
               
              while(m.size()<r-l+1){
                  char p = s.charAt(l);
                m.put(p,m.get(p)-1);
                if(m.get(p)==0){
                    m.remove(p);
                }
                l++;
              }
          }
          r++;

        }
        return ans;
    }
}
