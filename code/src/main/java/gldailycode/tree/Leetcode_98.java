package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_98 {
    private List<Integer> resultList = new ArrayList<>();

    public boolean isValidBST(TreeNode root) {
        traversal(root);
        for (int index = 1; index < resultList.size(); index++) {
            if (resultList.get(index) <= resultList.get(index - 1)) {
                return false;
            }
        }
        return true;
    }

    private void traversal(TreeNode node) {
        if (node == null) {
            return;
        }
        traversal(node.left);
        resultList.add(node.val);
        traversal(node.right);
    }
}
