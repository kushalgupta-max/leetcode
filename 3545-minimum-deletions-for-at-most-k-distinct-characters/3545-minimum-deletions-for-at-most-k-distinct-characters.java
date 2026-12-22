class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size()==k)
        {
            return 0;
        }
        int x=map.size();
        int count=0;
        for(int i=0;i<x-k;i++)
        {
            int min=Integer.MAX_VALUE;
            char v='v';
            for(char j:map.keySet())
            {
                if(map.get(j)<min)
                {
                    min=map.get(j);
                    v=j;
                }
            }
            count=count+map.get(v);
            map.remove(v);
        }
        return count;
    }
}