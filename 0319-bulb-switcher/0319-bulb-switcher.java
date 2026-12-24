class Solution {
    public int bulbSwitch(int n) {
        int i=1;
        int v=1;
        while(v<n)
        {
            i++;
            v=i*i;
        }
        if(v==n)
        {
            return i;
        }
        return --i;
    }
}