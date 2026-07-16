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
    public int maxLevelSum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<TreeNode> ans = new LinkedList<>();
        ans.add(root);
        ans.add(null);

        int level = 1;
        int answer = 1;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;

        while (!ans.isEmpty()) {
            TreeNode current = ans.remove();

            if (current == null) {
                if (sum > maxSum) {
                    maxSum = sum;
                    answer = level;
                }

                sum = 0;
                level++;

                if (!ans.isEmpty()) {
                    ans.add(null);
                }
            } else {
                sum += current.val;

                if (current.left != null) {
                    ans.add(current.left);
                }

                if (current.right != null) {
                    ans.add(current.right);
                }
            }
        }

        return answer;
    }
}