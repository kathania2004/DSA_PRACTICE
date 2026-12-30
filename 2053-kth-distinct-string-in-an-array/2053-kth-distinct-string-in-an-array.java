class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String ch : arr){
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        StringBuilder res = new StringBuilder();
        for(String s : arr){
            if(map.get(s) == 1){
                k--;
            if(k == 0){
                return s;
            }
            }
        }
        return "";
        
    }
}