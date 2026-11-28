class Solution {
    public int search(int[] l, int target) {
        int n=l.length;
        int start=0;
        int end=n-1;
        int mid=start+(end-start)/2;
        while(start<=end)
        {
            mid=start+(end-start)/2;
            if(target==l[mid])
            {
                return mid;
            }
            if(l[start]<=l[mid])
            {
                if(target<l[mid]&&target>=l[start])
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
                if(target>l[mid]&&target<=l[end])
                {
                    start=mid+1;
                }
                else
                {
                    end=mid-1;
                }
            }
        }
        return -1;
    }
}