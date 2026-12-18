class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int j=0;
        HashMap<Character,Integer>map=new HashMap<>();
        int maxfreq=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            maxfreq=Math.max(maxfreq,map.get(s.charAt(i)));
            int distinct=i-j+1-maxfreq;
            if(distinct>k)
            {
                while(j>=0&&distinct!=k)
                {
                    map.put(s.charAt(j),map.get(s.charAt(j))-1);
                    if(map.get(s.charAt(j))==0)
                    {
                        map.remove(s.charAt(j));
                    }
                    j++;
                    for(Integer v:map.values())
                    {
                        maxfreq=Math.max(maxfreq,v);
                    }
                    distinct=i-j+1-maxfreq;
                }
            }
            max=Math.max(max,i-j+1);
        }
    return max;
    }
}