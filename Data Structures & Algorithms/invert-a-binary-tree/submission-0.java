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

 /*
    we can use DFS to traverse the tree, swapping the left and right children of each parent node

    to do DFS we do it recursively, meaning we need to have a base case (something to end the recursive loop)

    this condition will be if the current node is null, then we just return

    otherwise we swap the children nodes

    time complexity: O(n) -> we need to traverse the whole tree to reverse it
    space complexity: O(n) -> we use recursion which uses space on the call stack, equivalent to the size of the tree
 */

class Solution {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
