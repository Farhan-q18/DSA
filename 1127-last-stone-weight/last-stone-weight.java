class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int n : stones){
            pq.add(n);
        }
        while(pq.size() > 1){
            int x = pq.remove();
            int y = pq.remove();
            if(x!=y){
                pq.add(x-y);
            }
        }
        if(pq.isEmpty()){
            return 0;
        }return pq.peek();
    }
}