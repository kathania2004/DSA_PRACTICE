class Solution {
    public int[] findErrorNums(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        int[] res = new int[2];
        int i = 1;
        for(int num : nums){
            if(map.get(num) == 2){
                res[0] = num;
            }
            if(i <= n && !map.containsKey(i)){
                res[1] = i;
            }
            i++;
        }
        return res;
    }
}