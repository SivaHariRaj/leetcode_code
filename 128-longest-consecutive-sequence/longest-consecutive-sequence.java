class Solution {
    public int longestConsecutive(int[] nums) {
     HashSet<Integer> set=new HashSet<>();
     if(nums.length==0)
     {
        return 0;
     }
     for(int i=0;i<nums.length;i++)
     {
        set.add(nums[i]);
     }   
     int max=1;
     for(int current:set)
     {
        
        if(!set.contains(current-1))
        {
        int cmax=1;
        while(set.contains(current+1))
        {
            cmax++;
           
            current++;
        }
         max=Math.max(cmax,max);
        }
     }
     return max;
    }
}