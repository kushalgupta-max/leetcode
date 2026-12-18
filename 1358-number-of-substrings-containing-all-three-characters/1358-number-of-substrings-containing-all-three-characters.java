class Solution {
    public int numberOfSubstrings(String s) {
        int n=s.length();
        int count=0;
        int j=0;
        int k=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
           map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            if(map.size()==3)
            {
                while(map.size()==3)
                {
                    map.put(s.charAt(j),map.get(s.charAt(j))-1);
                    if(map.get(s.charAt(j))==0)
                    {
                        map.remove(s.charAt(j));
                    }
                    j++;
                }
                j--;
                map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
            count=count+j+1;
            }
        }
        return count;
    }
}