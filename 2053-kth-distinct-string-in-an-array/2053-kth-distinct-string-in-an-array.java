class Solution {
    public String kthDistinct(String[] l, int k) {
        int n=l.length;
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(l[i],map.getOrDefault(l[i],0)+1);
        }
        int x=0;
        for(int i=0;i<n;i++)
        {
            if(map.get(l[i])==1)
            {
                x++;
            }
            if(x==k)
            {
                return l[i];
            }
        }
        return "";
    }
}