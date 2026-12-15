class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int left=0;
        HashSet<Integer>set=new HashSet<>();
        int sum=0;
        int max=0;
        for(int i=0;i<nums.length;i++)
        {
            while(set.contains(nums[i]))
            {
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            set.add(nums[i]);
            sum+=nums[i];
            max=Math.max(max,sum);
        }
        return max;
    }
}