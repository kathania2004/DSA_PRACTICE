class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        int res = 0;
        
        for(int key : map.keySet()){
            if(map.size() == 1 && map.get(key) > 1){
                return 0;
            }
            if(map.get(key) == 1){
                res += key;
            } 
        }
        return res;
        
    }
}