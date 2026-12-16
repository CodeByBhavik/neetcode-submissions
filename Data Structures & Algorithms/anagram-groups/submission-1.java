class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> map = new HashMap<>();

        for(String s : strs){
            int[] count = new int[26]; 
            for(int i = 0 ; i < s.length() ; i++){
                count[s.charAt(i) - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int n: count){
                sb.append("#");
                sb.append(n);
            }
            String key = sb.toString();
            if(!map.containsKey(key)){
                map.put(key , new ArrayList<String>());
            }
            map.get(key).add(s);
        }
        return new ArrayList(map.values());
    }
}
