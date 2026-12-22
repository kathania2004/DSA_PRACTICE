class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : hand){
            map.put(num,map.getOrDefault(num,0) + 1);
        }
        
        if(n % groupSize != 0){
            return false;
        }
        Arrays.sort(hand);
        for(int num : hand){
            if(map.get(num) > 0){
                for(int j = 0;j < groupSize;j++){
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