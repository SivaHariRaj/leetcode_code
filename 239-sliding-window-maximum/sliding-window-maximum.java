class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
            Deque<Integer> dq = new ArrayDeque<>();
            int[] answer=new int[nums.length-k+1];
            int left=0;
            for(int i=0;i<k;i++)
            {
                  while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[i])
                  {
                    dq.pollLast();
                  }
                  dq.offerLast(i);
            }
            answer[left]=nums[dq.peekFirst()];
            for(int j=k;j<nums.length;j++)
            {
                if(!dq.isEmpty() && dq.peekFirst()<=j-k)
                {
                    dq.pollFirst();
                }
                while(!dq.isEmpty() && nums[dq.peekLast()]<nums[j])
                {
                      dq.pollLast();
                }
                 dq.offerLast(j);
                 answer[++left]=nums[dq.peekFirst()];
            }
            return answer;


    }
}