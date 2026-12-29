class Solution {
    public String triangleType(int[] l) {
        int n=l.length;
        int sum=0;
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            set.add(l[i]);
            sum=sum+l[i];
        }
        for(int i=0;i<n;i++)
        {
            if(sum-l[i]<=l[i])
            {
                return "none";
            }
        }
        if(set.size()==3)
        {
            return "scalene";
        }
        else if(set.size()==1)
        {
            return "equilateral";
        }
        return "isosceles";

    }
}