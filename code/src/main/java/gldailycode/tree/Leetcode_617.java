package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_617 {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        // 其中一棵为空，直接返回另一棵（连同整棵子树接上）
        if (root1 == null) {
            return root2;
        }
        if (root2 == null) {
            return root1;
        }

        // 两棵都不空：值相加作为新节点，递归合并左右子树
        TreeNode newNode = new TreeNode(root1.val + root2.val);
        newNode.left = mergeTrees(root1.left, root2.left);
        newNode.right = mergeTrees(root1.right, root2.right);
        return newNode;
    }
}
