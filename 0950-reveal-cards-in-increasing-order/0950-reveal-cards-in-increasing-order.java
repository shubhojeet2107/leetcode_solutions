class Solution {
    public static int[] deckRevealedIncreasing(int[] deck){
        Deque<Integer> deque = new ArrayDeque<>();

        Arrays.sort(deck);

        for(int i=(deck.length-1); i>=0; i--){
            if(!deque.isEmpty()){
                deque.offerFirst(deque.pollLast());
            }
            deque.offerFirst(deck[i]);
        }

        int[] result = new int[deck.length];
        int i=0;
        while(!deque.isEmpty()){
            result[i] = deque.removeFirst();
            i++;
        }

        return result;
    }
}