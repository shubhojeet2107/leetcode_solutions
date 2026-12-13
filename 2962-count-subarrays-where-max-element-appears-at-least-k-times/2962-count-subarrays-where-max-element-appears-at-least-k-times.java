class Solution {
    public long countSubarrays(int[] nums, int k) {
        int max = 0;
        for(int i=0; i<nums.length; i++){
            max = Math.max(nums[i], max);
        }

        int left = 0;
        int count = 0;
        long total = 0;

        for(int right=0; right<nums.length; right++){
            if(nums[right] == max) count++;

            while(count >= k){
                total += (nums.length - right);

                if(nums[left] == max){
                    count--;
                }

                left++;
            }
        }

        return total;
    }
}