class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer>list=new ArrayList<>();
        HashSet<Integer>set=new HashSet<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++)
        {
            if(set.contains(bulbs.get(i)))
            {
                set.remove(bulbs.get(i));
            }
            else
            {
                set.add(bulbs.get(i));
            }
        }
        for(int i=0;i<n;i++)
        {
            if(set.contains(bulbs.get(i)))
            {
                list.add(bulbs.get(i));
                set.remove(bulbs.get(i));
            }
        }
        list.sort(Comparator.naturalOrder());
        return list;
    }
}