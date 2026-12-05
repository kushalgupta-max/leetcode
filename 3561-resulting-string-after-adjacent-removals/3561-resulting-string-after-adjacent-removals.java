class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Stack<Character>stack=new Stack<>();
        stack.push(s.charAt(0));
        for(int i=1;i<n;i++)
        {
            if(stack.isEmpty())
            {
                stack.push(s.charAt(i));
            }
            else if(stack.peek()==s.charAt(i)-1)
            {
                stack.pop();
            }
            else if(stack.peek()==s.charAt(i)+1)
            {
                stack.pop();
            }
            else if(stack.peek()=='z'&&s.charAt(i)=='a')
            {
                stack.pop();
            }
            else if(stack.peek()=='a'&&s.charAt(i)=='z')
            {
                stack.pop();
            }
            else
            {
                stack.push(s.charAt(i));
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char i:stack)
        {
            sb.append(i);
        }
        String t=new String(sb);
        return t;
    }
}