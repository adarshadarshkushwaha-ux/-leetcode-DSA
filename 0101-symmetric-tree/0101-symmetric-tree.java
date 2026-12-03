class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;   // both empty
        if (a == null || b == null) return false;  // only one empty
        if (a.val != b.val) return false;          // values differ

        return isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }
}