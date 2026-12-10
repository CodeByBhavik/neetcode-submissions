class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n : nums){
            map.put(n , map.getOrDefault(n, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> e : map.entrySet()){
            if((nums.length/3) < e.getValue()  ){
                list.add(e.getKey());
            }
        }
        return list;
    }
}