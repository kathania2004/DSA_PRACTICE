class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 1;
        int lastSeen = nums[i];
        int count = 0;
        while(j < n){
            if(nums[j] != lastSeen){
                i++;
                nums[i] = nums[j];
                lastSeen = nums[j];
            }
            j++;
        }
        return i + 1;
    }
}