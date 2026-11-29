class RecentCounter {
    Queue<Integer> queue = new LinkedList<>();

    public RecentCounter() {
        int counter = 0;
    }
    
    public int ping(int t) {
        int[] result = new int[2];
        result[0] = t - 3000;
        result[1] = t;

        queue.offer(t);

        while(queue.peek() < result[0]){
            queue.remove();
        }

        return queue.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */