class Solution {
    public int findMin(int[] l) {
        int n=l.length;
        int start=1;
        int end=n-2;
        int mid=0;
        while(start<=end)
        {
            mid=start+(end-start)/2;
            if(l[mid]<l[mid+1]&&l[mid]<l[mid-1])
            {
                return l[mid];
            }
            if(l[start]<=l[mid])
            {
                if(l[start]<l[end])
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
            }
            else
            {
                end=mid-1;
            }
        }
        int max=Math.min(l[0],l[mid]);
        max=Math.min(l[n-1],max);
        return max;
    }
}