package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_501 {
    private int curCount = 0;
    private int curValue = 0;
    private int maxCount = 0;
    private List<Integer> resultList = new ArrayList<>();
    
    public int[] findMode(TreeNode root) {
        dfs(root);
        return resultList.stream().mapToInt(Integer::intValue).toArray();
    }

    private void dfs(TreeNode node) {
        if (node == null) {
            return;
        }

        dfs(node.left);

        if (node.val == curValue) {
            curCount++;
        } else {
            curCount = 1;
            curValue = node.val;
        }

        if (curCount == maxCount) {
            resultList.add(node.val);
        }

        if (curCount > maxCount) {
            maxCount = curCount;
            resultList.clear();
            resultList.add(curValue);
        }

        dfs(node.right);
    }
}
