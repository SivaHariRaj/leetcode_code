class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        ArrayList<int[]> answer=new ArrayList<>();
        answer.add(intervals[0]);
        for(int i=1;i<intervals.length;i++)
        {
            int end=intervals[i][1];
            int end1=answer.get(answer.size() - 1)[1];
            int start=intervals[i][0];
            if(start<=end1)
            {
                int cend=Math.max(end,end1);
                answer.set(answer.size() - 1,new int[]{answer.get(answer.size() - 1)[0],cend});
            }
            else 
            {
                answer.add(new int[]{start,end});
            }
        }
        return answer.toArray(new int[answer.size()][2]);    
    }
}