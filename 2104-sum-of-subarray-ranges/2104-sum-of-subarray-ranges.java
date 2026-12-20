class Solution {
    public long subArrayRanges(int[] l) {
        int n=l.length;
        int lmin[]=new int[n];
        lmin[0]=0;
        Stack<Integer>stack=new Stack<>();
        stack.push(0);
        for(int i=1;i<n;i++)
        {
            if(l[stack.peek()]<l[i])
            {
                lmin[i]=stack.peek();
            }
            else
            {
                while(!stack.isEmpty()&&l[stack.peek()]>=l[i])
                {
                    stack.pop();
                }
                if(stack.isEmpty())
                {
                    lmin[i]=i;
                }
                else
                {
                    lmin[i]=stack.peek();
                }
            }
            stack.push(i);
        }
        while(!stack.isEmpty())
        {
            stack.pop();
        }
        int rmin[]=new int[n];
        rmin[n-1]=n-1;
        stack.push(n-1);
        for(int i=n-2;i>=0;i--)
        {
            if(l[stack.peek()]<l[i])
            {
                rmin[i]=stack.peek();
            }
            else
            {
                while(!stack.isEmpty()&&l[stack.peek()]>l[i])
                {
                    stack.pop();
                }
                if(stack.isEmpty())
                {
                    rmin[i]=i;
                }
                else
                {
                    rmin[i]=stack.peek();
                }
            }
            stack.push(i);
        }
        while(!stack.isEmpty())
        {
            stack.pop();
        }
        int lmax[]=new int[n];
        lmax[0]=0;
        stack.push(0);
        for(int i=1;i<n;i++)
        {
            if(l[stack.peek()]>l[i])
            {
                lmax[i]=stack.peek();
            }
            else
            {
                while(!stack.isEmpty()&&l[stack.peek()]<=l[i])
                {
                    stack.pop();
                }
                if(stack.isEmpty())
                {
                    lmax[i]=i;
                }
                else
                {
                    lmax[i]=stack.peek();
                }
            }
            stack.push(i);
        }
        while(!stack.isEmpty())
        {
            stack.pop();
        }
        int rmax[]=new int[n];
        rmax[n-1]=n-1;
        stack.push(n-1);
        for(int i=n-2;i>=0;i--)
        {
            if(l[stack.peek()]>l[i])
            {
                rmax[i]=stack.peek();
            }
            else
            {
                while(!stack.isEmpty()&&l[stack.peek()]<l[i])
                {
                    stack.pop();
                }
                if(stack.isEmpty())
                {
                    rmax[i]=i;
                }
                else
                {
                    rmax[i]=stack.peek();
                }
            }
            stack.push(i);
        }
        int subr=0;
        int subl=0;
        int rsub=0;
        int lsub=0;
        long sum=0;
        long pro=0;
        for(int i=0;i<n;i++)
        {
            if(lmin[i]==i)
            {
                subl=i+1;
            }
            else
            {
                subl=i-lmin[i];    
            }
            if(lmax[i]==i)
            {
                lsub=i+1;
            }
            else
            {
                lsub=i-lmax[i];
            }
            if(rmin[i]==i)
            {
                subr=n-i;
            }
            else
            {
                subr=rmin[i]-i;
            }
            if(rmax[i]==i)
            {
                rsub=n-i;
            }
            else
            {
                rsub=rmax[i]-i;
            }
            sum=sum+((long)lsub*rsub*l[i]);
            pro=pro+((long)subl*subr*l[i]);
        }
        long result=sum-pro;
        return result;
    }
}