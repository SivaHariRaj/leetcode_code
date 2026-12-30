class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int i=0;
        int n1=n;
        while(i< flowerbed.length)
        {
            if(n1==0)
            {
                return true;
            }
            else if(flowerbed[i]==1)
            {
                i+=2;
            }
            else if(flowerbed[i]==0 && i+1<= flowerbed.length-1 &&  flowerbed[i+1]==1)
            {
                  i+=3;
            }
            else
            {
                n1--;
                i+=2;
            }
        }
        if(n1==0)
        {
            return true;
        }
        else
        {
            return false;
        }
        
    }
}