class Solution {
    public int xorOperation(int n, int start) {
        int xor=start;
        int v=0;
        for(int i=1;i<n;i++)
        {
            v=start+2*i;
            xor=xor^v;
        }
        return xor;
    }
}