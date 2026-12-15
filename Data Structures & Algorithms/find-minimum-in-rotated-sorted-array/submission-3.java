class Solution {
    public int findMin(int[] nums) {
        int left=0,right=nums.length-1;
        int min=nums[right];
        int idx=0;
        while(left <= right){
            idx=(left + right) / 2;
            int e=nums[idx];
            if(e < min) {
                min=e;
                right=idx-1;
            }
            else if(e > min){
                left=idx+1;
            }
            else {
                break;
            }
        }
        return min;
    }
}
