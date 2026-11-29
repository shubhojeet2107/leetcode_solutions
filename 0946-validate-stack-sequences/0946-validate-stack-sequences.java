class Solution {
    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> stack = new Stack<>();
        int j = 0;

        for(int i=0; i<pushed.length; i++){
            stack.push(pushed[i]);

            while(!stack.isEmpty() && stack.peek() == popped[j]){
                stack.pop();
                j++;
            }
        }

        while(!stack.isEmpty()){
            if(stack.peek() != popped[j]) return false;
            else{
                stack.pop();
                j++;
            }
        }
        
        return stack.isEmpty();
    }
}