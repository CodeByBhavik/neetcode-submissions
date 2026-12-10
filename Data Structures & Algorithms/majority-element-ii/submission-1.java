class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        int limit=nums.length/3;
        for(int n:nums)
        {
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> nmap:map.entrySet())
        {
            int key=nmap.getKey();
            int value=nmap.getValue();
            if(value>limit)
            {
                arr.add(key);
            }
        }
        return arr;
    }
}