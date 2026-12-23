class Solution {
    public String minWindow(String s, String t) {
        int n=t.length();
        int m=s.length();
        int j=0;
        HashMap<Character,Integer>set=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            set.put(t.charAt(i),set.getOrDefault(t.charAt(i),0)+1);
        }
        HashMap<Character,Integer>map=new HashMap<>();
        int x=0;
        int p=Integer.MAX_VALUE;
        int left=Integer.MAX_VALUE;
        int right=Integer.MAX_VALUE;
        for(int i=0;i<m;i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            if(set.containsKey(s.charAt(i))&&map.get(s.charAt(i)).equals(set.get(s.charAt(i))))
            {
                x++;
            }
            if(x==set.size())
            {
                while(x==set.size())
                {
                    map.put(s.charAt(j),map.get(s.charAt(j))-1);
                    if(set.containsKey(s.charAt(j))&&map.get(s.charAt(j))<set.get(s.charAt(j)))
                    {
                        x--;
                    }
                    if(map.get(s.charAt(j))==0)
                    {
                        map.remove(s.charAt(j));
                    }
                    j++;
                }
                x++;
                j--;
                map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
                if(p>i-j+1)
                {
                    left=j;
                    right=i;
                    p=i-j+1;
                }
            }
        }
        if(left==Integer.MAX_VALUE)
        {
            return "";
        }
        StringBuilder sb=new StringBuilder();
        for(int i=left;i<=right;i++)
        {
            sb.append(s.charAt(i));
        }
        String v=new String(sb);
        return v;
    }
}