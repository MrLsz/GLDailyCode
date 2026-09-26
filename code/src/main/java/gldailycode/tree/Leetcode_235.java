package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_235 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return recursion(root, p, q);
    }

    private TreeNode recursion(TreeNode node, TreeNode p, TreeNode q) {
        if (node == null) {
            return null;
        }

        // p、q 都在左子树
        if (node.val > p.val && node.val > q.val) {
            return recursion(node.left, p, q);
        }

        // p、q 都在右子树
        if (node.val < p.val && node.val < q.val) {
            return recursion(node.right, p, q);
        }

        // p、q 分居两侧，或 node 本身就是 p/q 之一：当前节点即最近公共祖先
        return node;
    }
}
