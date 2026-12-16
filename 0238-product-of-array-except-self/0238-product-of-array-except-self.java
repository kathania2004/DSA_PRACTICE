class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        
        left[0] = 1;
        int product = 1;
        
        for(int i = 1;i < n;i++){
            
            product = product * nums[i - 1];
            left[i] = product;
        }
        int[] right = new int[n];
        right[n - 1] = 1;
        product = 1;
        for(int i = n - 2;i >= 0;i--){
            product = product * nums[i + 1];
            right[i] = product;
        }
        for(int i = 0;i < n;i++){
            if(i == 0){
                nums[i] = right[0];
            }else if(i == n - 1){
                nums[i] = left[n - 1];
            }else{
                int mul = left[i] * right[i];
                nums[i] = mul;  
            }
        }
        return nums;
    }
}