class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] bucket=new List[nums.length+1];
        int[] answer=new int[k];
        for(int x:map.keySet())
        {
            int freq=map.get(x);
            if(bucket[freq]==null)
            {
                bucket[freq]=new ArrayList<>();
            }
            bucket[freq].add(x);
        }
        int index=0;
        for(int j=nums.length;j>=0;j--)
        {
            if(bucket[j]!=null)
            {
                 for(int y:bucket[j])
                 {
                       answer[index]=y;
                       index++;
                       if(index==k)
                       {
                            return answer;
                       }
                 }

            }
        }
        return answer;
    }
}