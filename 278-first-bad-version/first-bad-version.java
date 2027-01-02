/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int answer=0;
        int left=1;
        int right=n;
       while(left<=right)
       {
           int version=left+(right-left)/2;
           if(isBadVersion(version))
           {
               answer=version;
               right=version-1;
           }
           else
           {
              left=version+1;
           }
       }
       return answer;
    }
}