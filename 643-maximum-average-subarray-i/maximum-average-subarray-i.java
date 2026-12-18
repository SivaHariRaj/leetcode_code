class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long avg=0;
        int left=0;
        for(int i=0;i<k;i++)
        {
            avg+=nums[i];
        }
        double max=(double)avg/k;
        for(int j=k;j<nums.length;j++)
        {
            avg=(avg-nums[left])+nums[j];
            left++;
            max=Math.max(max, ((double)avg/k));
        }
        return max;
    }
}