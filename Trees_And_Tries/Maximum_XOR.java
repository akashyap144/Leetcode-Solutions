class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {
        TrieNode root = new TrieNode();
        int maxXor = 0;

        int idx = 0;
        while (idx < nums.length) {
            int num = nums[idx];
            TrieNode curr = root;
            int bit = 30;

            while (bit >= 0) {
                int b = (num >>> bit) & 1;
                if (curr.children[b] == null) {
                    curr.children[b] = new TrieNode();
                }
                curr = curr.children[b];
                bit--;
            }

            curr = root;
            int currentXor = 0;
            bit = 30;

            while (bit >= 0) {
                int b = (num >>> bit) & 1;
                int opposite = b ^ 1;
                if (curr.children[opposite] != null) {
                    currentXor |= (1 << bit);
                    curr = curr.children[opposite];
                } else if (curr.children[b] != null) {
                    curr = curr.children[b];
                } else {
                    break;
                }
                bit--;
            }

            if (currentXor > maxXor) {
                maxXor = currentXor;
            }
            idx++;
        }

        return maxXor;
    }
}
