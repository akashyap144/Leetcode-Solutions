/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private int maxSum = 0;

    private static class SubtreeInfo {
        boolean isBST;
        int minVal;
        int maxVal;
        int sum;

        SubtreeInfo(boolean isBST, int minVal, int maxVal, int sum) {
            this.isBST = isBST;
            this.minVal = minVal;
            this.maxVal = maxVal;
            this.sum = sum;
        }
    }

    public int maxSumBST(TreeNode root) {
        maxSum = 0;
        dfs(root);
        return maxSum;
    }

    private SubtreeInfo dfs(TreeNode node) {
        if (node == null) {
            return new SubtreeInfo(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }

        SubtreeInfo left = dfs(node.left);
        SubtreeInfo right = dfs(node.right);

        if (left.isBST && right.isBST && left.maxVal < node.val && node.val < right.minVal) {
            int sum = left.sum + node.val + right.sum;
            maxSum = Math.max(maxSum, sum);
            int minVal = Math.min(node.val, left.minVal);
            int maxVal = Math.max(node.val, right.maxVal);
            return new SubtreeInfo(true, minVal, maxVal, sum);
        }

        return new SubtreeInfo(false, 0, 0, 0);
    }
}
