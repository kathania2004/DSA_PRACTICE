class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        if(map.size() <= k){
            return 0;
        }
        int removal = map.size() - k;
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);
        int result = 0;
        for(int i = 0;i < removal;i++){
            result += freq.get(i);
        }
        
        return result;
    }
}