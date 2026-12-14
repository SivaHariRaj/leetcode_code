class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int cur=0;
        for(int i=0;i<nums.length;i++)
        {
            cur+=nums[i];
            count+=map.getOrDefault(cur-goal,0);
            map.put(cur,map.getOrDefault(cur,0)+1);
        }
        return count;
    }
}