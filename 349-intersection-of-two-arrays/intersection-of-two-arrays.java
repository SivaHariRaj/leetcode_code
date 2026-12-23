class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> map=new HashSet<>();
        for(int i=0;i<nums1.length;i++)
        {
            map.add(nums1[i]);
        }
        HashSet<Integer> answer=new HashSet<>();
       for(int j=0;j<nums2.length;j++)
        {
            if(map.contains(nums2[j]))
            {
                    answer.add(nums2[j]);
            }            
        }
        int[] arr = new int[answer.size()];

int i = 0;

for(int num : answer)
{
    arr[i] = num;
    i++;
}

return arr;
    }
}