package gldailycode.tree;

import java.util.HashSet;
import java.util.Set;

import gldailycode.common.TreeNode;

public class Leetcode_653 {
    public boolean findTarget(TreeNode root, int k) {
        return recursion(root, k, new HashSet<>());
    }

    public boolean recursion(TreeNode node, int k, Set<Integer> recordSet) {
        if (node == null) {
            return false;
        }

        if (recordSet.contains(k - node.val)) {
            return true;
        }

        recordSet.add(node.val);

        return recursion(node.right, k, recordSet) || recursion(node.left, k, recordSet);
    }
}
