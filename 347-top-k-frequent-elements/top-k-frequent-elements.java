class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int n: nums){
            map.put(n,map.getOrDefault(n,0)+1);

        }
        List<List<Integer>> bucket = new ArrayList<>();
        for(int i=0; i<=nums.length;i++){
            bucket.add(new ArrayList<>());

        }

        for(int n : map.keySet()){
            int freq = map.get(n);
            bucket.get(freq).add(n);  // after storing elements frequency wise in the bucket 
        }
// now creating the result array
// as k = 2 the result array has two positions
        int[] result = new int[k];
        int index = 0;

        for(int i=nums.length; i>= 1; i--){
            for(int n: bucket.get(i)){
                result[index++] = n;

                if(index == k){
                    return result;
                }
            }
        }
        return result;
        
    }
}
