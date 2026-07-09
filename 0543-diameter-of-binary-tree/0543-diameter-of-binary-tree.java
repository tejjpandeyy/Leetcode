class Solution {

    public int diameterOfBinaryTree(TreeNode root) {

        if (root == null)
            return 0;

        int lheight = height(root.left);
        int rheight = height(root.right);

        int ldia = diameterOfBinaryTree(root.left);
        int rdia = diameterOfBinaryTree(root.right);

        return Math.max(lheight + rheight,
                        Math.max(ldia, rdia));
    }

    public int height(TreeNode root) {

        if (root == null)
            return 0;

        return 1 + Math.max(height(root.left),
                            height(root.right));
    }
}