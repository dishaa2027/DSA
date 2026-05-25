class Solution {
    public void moveZeroes(int[] nums) {
        int k = 0; // position to place next non-zero

        // Step 1: move all non-zero elements forward
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[k] = nums[i];
                k++;
            }
        }

        // Step 2: fill remaining positions with 0
        while (k < nums.length) {
            nums[k] = 0;
            k++;
        }
    }
}