class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;
        int i = 0;
        while (i < nums.length) {
            result ^= nums[i];
            i++;
        }
        return result;
    }
}
