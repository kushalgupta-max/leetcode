class Solution {
    public int differenceOfSums(int n, int m) {
        int sum=0;
        int pro=0;
        for(int i=1;i<=n;i++)
        {
            if(i%m==0)
            {
                pro=pro+i;
            }
            sum=sum+i;
        }
        return (sum-pro)-pro;
    }
}