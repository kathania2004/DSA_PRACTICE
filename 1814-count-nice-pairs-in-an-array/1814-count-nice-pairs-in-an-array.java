class Solution {
    public int countNicePairs(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0;i < n;i++){
            int eq = nums[i] - reverseNum(nums[i]);
            map.put(eq,map.getOrDefault(eq,0) + 1);
        }
        int MOD = 1_000_000_007;
        long result = 0;
        for(int freq : map.values()){
            result = (result + (long) freq * (freq - 1) / 2 ) % MOD;
        }
        return (int) result;
    }
    public int reverseNum(int num){
        int reverse = 0;
        while(num > 0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return reverse;
    }
}