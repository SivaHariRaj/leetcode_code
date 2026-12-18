class Solution {
    public int lengthOfLongestSubstring(String s)
    {
           HashSet<Character> set = new HashSet<>();
           int left=0;
           int count=0;
           int max=0;
           for(int i=0;i<s.length();i++)
           {
              while(set.contains(s.charAt(i)))
              {
                  char s1=s.charAt(left);
                  left++;
                  set.remove(s1);
              }
              set.add(s.charAt(i));
              count= i - left + 1;
              max=Math.max(max,count);
           }
           return max;

    }
}