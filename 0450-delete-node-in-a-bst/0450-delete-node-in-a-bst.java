class Solution {

    public TreeNode deleteNode(TreeNode root, int key) {

        if (root == null) {
            return null;
        }

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        else {

            // Case 1: Leaf node
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: One child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            TreeNode inorder = inorderS(root.right);

            root.val = inorder.val;

            root.right = deleteNode(root.right, inorder.val);
        }

        return root;
    }

    public TreeNode inorderS(TreeNode root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }
}