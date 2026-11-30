class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int sum = 0;
        
        int size = 32;
        while (size <= (nums.length + 1) * 3) {
            size <<= 1;
        }
        int mask = size - 1;
        
        int[] keys = new int[size];
        int[] vals = new int[size];
        boolean[] occupied = new boolean[size];
        
        keys[0] = 0;
        vals[0] = 1;
        occupied[0] = true;
        
        for (int num : nums) {
            sum += num;
            int target = sum - k;
            
            int idx = ((target ^ (target >>> 16)) * 0x45d9f3b) & mask;
            while (occupied[idx]) {
                if (keys[idx] == target) {
                    count += vals[idx];
                    break;
                }
                idx = (idx + 1) & mask;
            }
            
            idx = ((sum ^ (sum >>> 16)) * 0x45d9f3b) & mask;
            while (occupied[idx]) {
                if (keys[idx] == sum) {
                    vals[idx]++;
                    break;
                }
                idx = (idx + 1) & mask;
            }
            if (!occupied[idx]) {
                occupied[idx] = true;
                keys[idx] = sum;
                vals[idx] = 1;
            }
        }
        
        return count;
    }
}
