class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s: strs){
            sb.append("*").append(s.length()).append("#").append(s).append("&");
        }
        String enCode = sb.toString();
        return enCode;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = str.indexOf("#" , i + 1);
            int length = Integer.parseInt(str.substring(i + 1,j));
            result.add(str.substring(j+ 1 , j + length + 1));
            i = j + 1 + length + 1;
           // *2#hi&*3#a#b&
        }
        return result;
    }
}

//["hi", "a#b"]  →  "2#hi3#a#b"
