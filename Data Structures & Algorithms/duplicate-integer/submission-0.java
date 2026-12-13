class Solution {
    public boolean hasDuplicate(int[] nums) {
        int len=nums.length;
        for(int i=0;i<len;i++){
            for(int j=0;j<nums.length;j++){
                if(j!=i && nums[j]==nums[i]) return true;
            }
        }
        return false;
    }
}