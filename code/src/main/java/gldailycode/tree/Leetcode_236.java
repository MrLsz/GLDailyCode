package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_236 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return traversal(root, p, q);
    }

    private TreeNode traversal(TreeNode node, TreeNode p, TreeNode q) {
        if (node == null) {
            return null;
        }

        // 命中目标节点：直接上抛（包含 p 是 q 祖先的情形）
        if (node == p || node == q) {
            return node;
        }

        TreeNode leftNode = traversal(node.left, p, q);
        TreeNode rightNode = traversal(node.right, p, q);
        // 左右各命中一个：当前节点就是最近公共祖先
        if (leftNode != null && rightNode != null) {
            return node;
        }

        // 只有一侧命中：把命中结果继续上抛
        return leftNode != null ? leftNode : rightNode;
    }
}
