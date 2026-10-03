package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_637 {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.add(root);
        while(!deque.isEmpty()) {
            int levelSize = deque.size();
            long levelSum = 0;
            for (int index = 0; index < levelSize; index++) {
                TreeNode node = deque.pollFirst();
                levelSum += node.val;

                if (node.left != null) {
                    deque.addLast(node.left);
                }

                if (node.right != null) {
                    deque.addLast(node.right);
                }
            }

            resultList.add(levelSum / (levelSize * 1.0));
        }
        
        return resultList;
    }
}
