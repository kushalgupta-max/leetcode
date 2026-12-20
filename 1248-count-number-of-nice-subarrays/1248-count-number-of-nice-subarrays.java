class Solution {
    public int numberOfSubarrays(int[] l, int k) {
        int n=l.length;
        int j=0;
        int count=0;
        int v=0;
        int sub=0;
        for(int i=0;i<n;i++)
        {
            if(l[i]%2!=0)
            {
                count++;
            }
            if(count>k)
            {
                v=j+1;
                j++;
                count--;
            }
            if(count==k)
            {
                while(l[j]%2==0)
                {
                    j++;
                }
                sub=sub+j-v+1;
            }
        }
        return sub;
    }
}