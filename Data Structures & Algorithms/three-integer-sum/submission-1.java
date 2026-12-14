class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i=0;
        int len=nums.length-1;
        Arrays.sort(nums);
        List<List<Integer>> results=new ArrayList<>();
        while(i<len){
            if(i>0 && nums[i]==nums[i-1]){
                i++;
                continue;
            }
            int j=i+1,k=len;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0)
                {
                    results.add(List.of(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]) j++;
                    while(j<k && nums[k]==nums[k+1]) k--;
                }
                else if(sum<0)
                {
                    j++;
                }
                else
                {
                    k--;
                }
            }
            i++;
        }
        return results;
    }
}
