package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_144 {
    private List<Integer> resultList = new ArrayList<>();
    public List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) {
            return resultList;
        }

        recursion(root);
        return resultList;
    }

    public void recursion(TreeNode node) {
        if (node == null) {
            return;
        }

        resultList.add(node.val);
        recursion(node.left);
        recursion(node.right);
    }
}
