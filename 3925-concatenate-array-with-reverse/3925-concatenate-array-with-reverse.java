class Solution {
    public int[] concatWithReverse(int[] nums) {
        int len = nums.length;
        int[] ans = new int[len * 2];

        for (int i = 0; i < len; i++) {
            ans[i] = nums[i];
        }
        for (int i = 0; i < len; i++) {
            ans[i + len] = nums[len - i - 1];
        }

        return ans;

    }
}