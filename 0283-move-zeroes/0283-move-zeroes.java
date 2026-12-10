class Solution {
    public void moveZeroes(int[] nums) {
        
        int count = 0;

        // If the element is non-zero, replace the element
        // at index 'count' with this element and increment
        // count
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0)
                nums[count++] = nums[i];
        }

        // Now all non-zero elements have been shifted to
        // the front. Make all elements 0 from count to end.
        while (count < nums.length)
            nums[count++] = 0;
    }
}