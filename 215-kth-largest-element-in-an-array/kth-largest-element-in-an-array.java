import java.util.*;
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> map = new PriorityQueue<>();
        for(int n:nums){
            map.add(n);

            if(map.size() > k){
            map.poll();
            }
        }
        
        return map.peek();
        
    }
}