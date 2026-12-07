class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer , Integer> map = new HashMap<>();
        for(int num: nums){
            map.put(num , map.getOrDefault(num, 0) +1 );
        }

        int[] arr = new int[k];
        for(int r = 0; r < k ; r++){
            int bestKey = 0;
            int bestCount = 0;
            for(Map.Entry<Integer, Integer> e: map.entrySet()){
                if(bestCount < e.getValue()){
                    bestKey = e.getKey();
                    bestCount = e.getValue();
                }
            }
            map.remove(bestKey);
            arr[r] = bestKey;
        }
        return arr;
    }
}
