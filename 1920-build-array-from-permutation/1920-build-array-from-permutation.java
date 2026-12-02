class Solution {
    public int[] buildArray(int[] l) {
        int n=l.length-1;
        int k[]=new int[l.length];
        for(int i=0;i<=n;i++)
        {
            k[i]=l[l[i]];
        }
        return k;
    }
}