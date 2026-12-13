class Solution {
    public int search(int[] nums, int t) {
        int ans = -1 ;
        for(int i = 0 ; i < nums.length;i++){
            if(nums[i]==t){
                ans = i;
            }
        }
        return ans;
    }
}
