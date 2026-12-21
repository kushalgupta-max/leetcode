class Solution {
    public int subarraysWithKDistinct(int[] l, int k) {
        int n=l.length;
        int j=0;
        int v=0;
        int count=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            map.put(l[i],map.getOrDefault(l[i],0)+1);
            if(map.size()>k)
            {
                while(map.size()!=k)
                {
                    map.put(l[j],map.get(l[j])-1);
                    if(map.get(l[j])==0)
                    {
                        map.remove(l[j]);
                    }
                    j++;
                }
                v=j;
            }
            if(map.size()==k)
            {
                while(map.size()==k)
                {
                    map.put(l[j],map.get(l[j])-1);
                    if(map.get(l[j])==0)
                    {
                        map.remove(l[j]);
                    }
                    j++;
                }
                j--;
                map.put(l[j],map.getOrDefault(l[j],0)+1);
                count=count+j-v+1;
            }
        }
        return count;
    }
}