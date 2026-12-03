class Solution {
    public int removeDuplicates(int[] l) {
        int n=l.length-1;
        int x=0;
        for(int i=1;i<=n;i++)
        {
            if(l[i]!=l[x])
            {
                x++;
                l[x]=l[i];
            }
        }
        return x + 1;
    }
}