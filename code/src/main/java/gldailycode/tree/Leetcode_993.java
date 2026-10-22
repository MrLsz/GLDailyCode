package gldailycode.tree;

import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_993 {

    private int xDepth = -1;
    private  TreeNode xPreNode = null;

    private int yDepth = -1;
    private TreeNode yPTreeNode = null;

    public boolean isCousins(TreeNode root, int x, int y) {
        recursion(root, null, x, y, 0);
        return xDepth == yDepth && xPreNode != yPTreeNode;
    }

    public void recursion(TreeNode node, TreeNode preNode, int x, int y, int currentDepth) {
        if (node == null) {
            return;
        }

        if (node.val == x) {
            xDepth = currentDepth;
            xPreNode = preNode;
        }

        if (node.val == y) {
            yDepth = currentDepth;
            yPTreeNode = preNode;
        }

        if (xDepth == -1 || yDepth == -1) {
            recursion(node.left, node, x, y,  currentDepth + 1);
            recursion(node.right, node, x, y, currentDepth + 1);
        }
    }
}
