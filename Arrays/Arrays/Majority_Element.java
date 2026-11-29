import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        int threshold = nums.length / 2;
        
        for (int num : nums) {
            int count = counts.getOrDefault(num, 0) + 1;
            if (count > threshold) {
                return num;
            }
            counts.put(num, count);
        }
        
        return -1; 
    }
}
