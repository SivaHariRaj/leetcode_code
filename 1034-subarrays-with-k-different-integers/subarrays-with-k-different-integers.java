class Solution {
     public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
    public int atMost(int[] nums, int k) {
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        
        int left=0;
        for(int k1=0;k1<nums.length;k1++)
        {
            map.put(nums[k1],map.getOrDefault(nums[k1],0)+1);
            while(map.size()>k)
            {
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0)
                {
                     map.remove(nums[left]);
                }
                left++;
            }
            count+=(k1-left)+1;
        }
        return count;
    }
}