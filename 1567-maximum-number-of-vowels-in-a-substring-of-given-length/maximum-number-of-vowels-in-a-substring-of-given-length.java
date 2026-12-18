class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int maxcount=0;
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                count++;
            }
        }
        maxcount=Math.max(count,maxcount);
        int left=0;
        for(int right=k;right<s.length();right++)
        {
            char ch1=s.charAt(left);
            if(ch1 == 'a' || ch1 == 'e' || ch1 == 'i' || ch1 == 'o' || ch1 == 'u')
            {
                count--;
            }
            left++;
            char ch2=s.charAt(right);
            if(ch2 == 'a' || ch2 == 'e' || ch2 == 'i' || ch2 == 'o' || ch2 == 'u')
            {
                count++;
            }
             maxcount=Math.max(count,maxcount);
        }
        return maxcount;
    }
}