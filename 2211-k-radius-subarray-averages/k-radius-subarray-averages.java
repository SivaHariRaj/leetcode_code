class Solution {
    public int[] getAverages(int[] nums, int k)
    {
         long[] prefix = new long[nums.length];
         prefix[0]=nums[0];
        long p=prefix[0];
         int []answer=new int[nums.length];
         for(int i1=1;i1<nums.length;i1++)
         {
            p+=nums[i1];
            prefix[i1]=p;
         }
         for(int i=0;i<nums.length;i++)
         {
            if(i<k || i+k>=nums.length)
            {
                answer[i]=-1;
            }
            else
            {
                long sum=0;
                if(i-k-1<0)
                {
                    sum=prefix[i+k];
                }
                else
                {
                   sum=prefix[i+k]-prefix[i-k-1];
                }
            answer[i]=(int)(sum/(2*k+1));
            }
         }
         return  answer;

    }
}