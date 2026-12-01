import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] frequencyBucket = new List[nums.length + 1];
        for (int key : countMap.keySet()) {
            int frequency = countMap.get(key);
            if (frequencyBucket[frequency] == null) {
                frequencyBucket[frequency] = new ArrayList<>();
            }
            frequencyBucket[frequency].add(key);
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = frequencyBucket.length - 1; i >= 0 && index < k; i--) {
            if (frequencyBucket[i] != null) {
                for (int num : frequencyBucket[i]) {
                    result[index++] = num;
                    if (index == k) {
                        break;
                    }
                }
            }
        }

        return result;
    }
}
