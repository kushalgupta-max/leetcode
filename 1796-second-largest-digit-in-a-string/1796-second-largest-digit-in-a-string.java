class Solution {
    public int secondHighest(String s) {
        String t=s.replaceAll("[a-z]","");
        int n=t.length();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            max=Math.max(max,t.charAt(i)-'0');
        }
        int sex=-1;
        for(int i=0;i<n;i++)
        {
            if(t.charAt(i)-'0'!=max)
            {
                sex=Math.max(sex,t.charAt(i)-'0');
            }
        }
        return sex;
    }
}