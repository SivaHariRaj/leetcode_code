class Solution
{
    public boolean checkInclusion(String s1, String s2)
    {
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        int n=s1.length();
        int m=s2.length();
        for(int i=0;i<n;i++)
        {
              freq1[s1.charAt(i)-'a']++;
        }
        if(m<n)
        {
            return false;
        }
        for(int j=0;j<n;j++)
        {
            freq2[s2.charAt(j)-'a']++;
        }
        if(Arrays.equals(freq1,freq2))
        {
              return true;
        }
        int left=0;
         for(int k=n;k<m;k++)
         {
            freq2[s2.charAt(left)-'a']--;
            left++;
            freq2[s2.charAt(k)-'a']++;
            if(Arrays.equals(freq1,freq2))
            {
              return true;
            }
         }
         return false;
    }
}