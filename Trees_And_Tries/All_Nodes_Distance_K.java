import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> result = new ArrayList<>();
        if (root == null || target == null) {
            return result;
        }

        // 1. Build child -> parent map using BFS
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        Queue<TreeNode> buildQueue = new LinkedList<>();
        buildQueue.offer(root);

        while (!buildQueue.isEmpty()) {
            TreeNode curr = buildQueue.poll();
            if (curr.left != null) {
                parentMap.put(curr.left, curr);
                buildQueue.offer(curr.left);
            }
            if (curr.right != null) {
                parentMap.put(curr.right, curr);
                buildQueue.offer(curr.right);
            }
        }

        // 2. BFS outward from target up to distance k
        Queue<TreeNode> bfsQueue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        bfsQueue.offer(target);
        visited.add(target);

        int currentDistance = 0;

        while (!bfsQueue.isEmpty()) {
            int levelSize = bfsQueue.size();

            if (currentDistance == k) {
                while (!bfsQueue.isEmpty()) {
                    result.add(bfsQueue.poll().val);
                }
                return result;
            }

            int i = 0;
            while (i < levelSize) {
                TreeNode curr = bfsQueue.poll();

                if (curr.left != null && !visited.contains(curr.left)) {
                    visited.add(curr.left);
                    bfsQueue.offer(curr.left);
                }
                if (curr.right != null && !visited.contains(curr.right)) {
                    visited.add(curr.right);
                    bfsQueue.offer(curr.right);
                }

                TreeNode parent = parentMap.get(curr);
                if (parent != null && !visited.contains(parent)) {
                    visited.add(parent);
                    bfsQueue.offer(parent);
                }

                i++;
            }

            currentDistance++;
        }

        return result;
    }
}
