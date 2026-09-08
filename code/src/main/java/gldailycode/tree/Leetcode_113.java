package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_113 {

    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        traversal(root, new ArrayList<>(), 0, targetSum);
        return resultList; 
    }

    public void traversal(TreeNode node, List<Integer> pathList, int curCount, int targetSum) {
        if (node == null) {
            return;
        }

        pathList.add(node.val);
        int newCount = curCount + node.val;
        if (node.left == null && node.right == null) {
            if (newCount == targetSum) {
                resultList.add(new ArrayList<>(pathList));
            }

            return;
        }

        if (node.left != null) {
            traversal(node.left, pathList, newCount, targetSum);
            pathList.remove(pathList.size() - 1);
        }
        
        if (node.right != null) {
            traversal(node.right, pathList, newCount, targetSum);
            pathList.remove(pathList.size() - 1);
        }
    }
}
