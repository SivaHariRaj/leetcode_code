class Solution {
    public int longestOnes(int[] nums, int k) {
        int cz=0;
        int max=0;
        int left=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==1)
            {
               max=Math.max(max,i-left+1);
            }
            else
            {
                cz++;
                while(cz>k)
                {
                    if(nums[left]==0)
                    {
                        cz--;
                    }
                    left++;
                }
                max=Math.max(max,i-left+1);
            }
        }
        return max;
    }
}