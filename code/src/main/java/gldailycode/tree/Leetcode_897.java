package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_897 {
    public TreeNode increasingBST(TreeNode root) {
        
        List<Integer> numberList = new ArrayList<>();
        dfs(root, numberList);
        return buildTree(numberList, 0);
    }

    private void dfs(TreeNode node, List<Integer> numberList) {
        if (node == null){
            return;
        }

        dfs(node.left, numberList);
        numberList.add(node.val);
        dfs(node.right, numberList);
    }

    private TreeNode buildTree(List<Integer> numberList, Integer index) {
        if (index >= numberList.size()) {
            return null;
        }

        TreeNode node = new TreeNode(numberList.get(index));
        node.right = buildTree(numberList, index + 1);
        return node;
    }
}
