class Solution {
    public int[] sortedSquares(int[] nums)
    {
        int[] answer=new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int j=nums.length-1;
        while(left<=right)
        {
            if(nums[left] * nums[left] < nums[right] * nums[right])
            {
                answer[j]=nums[right] * nums[right];
                right--;
            }
            else
            {
                answer[j]=nums[left] * nums[left];
                left++;
            }
            j--;
        }
        return answer;
    }
}