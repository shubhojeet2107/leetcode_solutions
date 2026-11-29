class Solution {
    public static int longestValidParentheses(String str){
        Stack<Integer> stack = new Stack<>();
        int maxLen = 0;
        stack.push(-1);

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);

            if(ch == '(') stack.push(i);
            else{
                stack.pop();
                if(stack.isEmpty()) stack.push(i);
                else{
                    int len = i - stack.peek();
                    maxLen = Math.max(len, maxLen);
                }
            }
        }

        return maxLen;
    }
}