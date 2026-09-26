package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_230 {
    List<Integer> resultList = new ArrayList<>();
    
    public int kthSmallest(TreeNode root, int k) {
        recursion(root);
        if (resultList.size() < k || k <= 0) {
            return -1;
        }

        return resultList.get(k - 1);
    }

    public void recursion(TreeNode node) {
        if (node == null) {
            return;
        }

        recursion(node.left);
        resultList.add(node.val);
        recursion(node.right);
    }


}