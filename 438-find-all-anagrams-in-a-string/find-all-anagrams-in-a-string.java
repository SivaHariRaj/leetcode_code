class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> list=new ArrayList<>();
        int n=s.length();
        int m=p.length();
        if(n<m)
        {
            return list;
        }
        int left=0;
        int []freq1=new int[26];
        int []freq2=new int[26];
        for(int i=0;i<m;i++)
        {
            freq1[p.charAt(i)-'a']++;
        }
        for(int j=0;j<m;j++)
        {
            freq2[s.charAt(j)-'a']++;
        }
        if(n==m && Arrays.equals(freq1,freq2))
        {
            list.add(0);
            return list;
        }
        if(n==m && !Arrays.equals(freq1,freq2))
        {
            return list;
        }
        if(n!=m && Arrays.equals(freq1,freq2))
        {
            list.add(0);
        }
        for(int k=m;k<n;k++)
        {
            freq2[s.charAt(left)-'a']--;
            left++;
            freq2[s.charAt(k)-'a']++;
            if(Arrays.equals(freq1,freq2))
            {
                list.add(left);
            }
        }
        return list;
    }
}