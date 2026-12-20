class Solution {
    public int characterReplacement(String s, int k) {
        int[]freq=new int[26];
        int left=0;
        int max=0;
        for(int right=0;right<s.length();right++)
        {
               char ch = s.charAt(right);
               freq[ch-'A']++;
                int maxfrequency=0;
                for(int i=0;i<26;i++)
                {
                      maxfrequency=Math.max(maxfrequency,freq[i]);
                }
                while((right-left+1)-maxfrequency>k)
                {
                      char ch1 = s.charAt(left);
               freq[ch1-'A']--;
                      left++;
                      maxfrequency = 0;
                for(int i=0;i<26;i++)
                {
                      maxfrequency=Math.max(maxfrequency,freq[i]);
                }                       
                }
          
                max=Math.max((right-left+1),max);
        }
        return max;
         
    }
}