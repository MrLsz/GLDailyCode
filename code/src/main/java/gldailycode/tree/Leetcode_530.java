package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_530 {
    private List<Integer> numList = new ArrayList<>();
    public int getMinimumDifference(TreeNode root) {
        recursion(root);
        
        int resultNum = Integer.MAX_VALUE;
        for (int index = 1; index < numList.size(); index++) {
            resultNum = Math.min(resultNum, numList.get(index) - numList.get(index - 1));
        }

        return resultNum;
    }

    private void recursion(TreeNode node) {
        if (node == null) {
            return;
        }

        recursion(node.left);
        numList.add(node.val);
        recursion(node.right);
    }
}
