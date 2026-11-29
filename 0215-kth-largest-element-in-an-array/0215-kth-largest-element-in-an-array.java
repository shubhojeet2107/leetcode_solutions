class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for(int i=0; i<nums.length; i++){
            queue.offer(nums[i]);
        }

        int num = (nums.length - k);
        while(num > 0){
            queue.poll();
            num--;
        }

        return queue.poll();
    }
}