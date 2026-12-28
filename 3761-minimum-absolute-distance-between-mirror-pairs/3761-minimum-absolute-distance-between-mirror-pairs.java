class Solution {
    public int minMirrorPairDistance(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        int minDist = Integer.MAX_VALUE;
        for(int i = 0;i < n;i++){
            int num = nums[i];
            if(map.containsKey(num)){
                int dist = Math.abs(i - map.get(num));
                minDist = Math.min(minDist,dist);
            }
            int rev = reverse(num);
            map.put(rev,i);
        }
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
    public int reverse(int num){
        int rev = 0;
        while(num > 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        return rev;
    }
}