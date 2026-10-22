package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_872 {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> node1List = new ArrayList<>();
        List<Integer> node2List = new ArrayList<>();

        convertTree(root1, node1List);
        convertTree(root2, node2List);
        return node1List.equals(node2List);
    }

    private void convertTree(TreeNode node, List<Integer> pathList) {
        if (node == null) {
            return;
        }

        if (node.left == null && node.right == null) {
            pathList.add(node.val);
            return;
        }

        convertTree(node.left, pathList);
        convertTree(node.right, pathList);
    }
}
