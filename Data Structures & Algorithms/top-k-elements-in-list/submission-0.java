class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int key = nums[i];
            if (map.containsKey(key)) {
                int freq = map.get(key);
                map.put(key, freq + 1);
            } else
                map.put(key, 1);
        }
        int iter=0;
        int[][] vals=new int[map.size()][2];
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            vals[iter][0]=entry.getKey();
            vals[iter][1]=entry.getValue();
            iter++;
        }
        Arrays.sort(vals,(a,b)->Integer.compare(b[1],a[1]));
        int[] results=new int[k];
        for(int i=0;i<k;i++){
            results[i]=vals[i][0];
        }
        return results;
    }
}
