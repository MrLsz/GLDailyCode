package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_103 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }

        // 层序遍历基础上，用 reverseFlag 控制奇数层（从 0 起数）反转
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.addLast(root);

        boolean reverseFlag = false;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> levelValues = new ArrayList<>();
            for (int index = 0; index < levelSize; index++) {
                TreeNode node = queue.pollFirst();
                levelValues.add(node.val);

                if (node.left != null) {
                    queue.addLast(node.left);
                }
                if (node.right != null) {
                    queue.addLast(node.right);
                }
            }

            // 奇数层（第 1、3、5… 层）要求从右往左，把本层结果原地反转
            if (reverseFlag) {
                Collections.reverse(levelValues);
            }
            resultList.add(levelValues);
            reverseFlag = !reverseFlag;
        }

        return resultList;
    }
}
