class Solution {
    public boolean isPrefixString(String s, String[] l) {
        int n=l.length;
        String res=l[0];
        if(res.equals(s))
        {
            return true;
        }
        for(int i=1;i<n;i++)
        {
            res=res+l[i];
            if(res.equals(s))
            {
                return true;
            }
        }
        return false;
    }
}