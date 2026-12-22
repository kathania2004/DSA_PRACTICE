class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        if(n % k != 0){
            return false;
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        for(int num : nums){
            if(map.get(num) > 0){
                for(int j = 0;j < k;j++){
                    int current = num + j;
                    if(!map.containsKey(current) || map.get(current) == 0){
                        return false;
                    }
                    map.put(current,map.get(current) - 1);
                }
            }
        }
        return true;
    }
}