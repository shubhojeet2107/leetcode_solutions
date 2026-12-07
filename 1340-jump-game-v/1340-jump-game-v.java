class Solution {
    int[] dp;
    public int maxJumps(int[] arr, int d) {
        dp = new int[arr.length];
        int result = 0;

        for(int i=0; i<arr.length; i++){
            result = Math.max(result, solve(arr, d, i));
        }

        return result;
    }

    public int solve(int[] arr, int d, int i){
        if(dp[i] != 0) return dp[i];

        int ans = 1;

        //Check left side
        for(int j=i-1; j>=Math.max(0, i-d); j--){
            if(arr[j] >= arr[i]) break;

            ans = Math.max(ans, 1 + solve(arr, d, j));
        }

        //Check right side
        for(int j=i+1; j<=Math.min(arr.length-1, i+d); j++){
            if(arr[j] >= arr[i]) break;

            ans = Math.max(ans, 1 + solve(arr, d, j));
        }

        return dp[i] = ans;
    }
}