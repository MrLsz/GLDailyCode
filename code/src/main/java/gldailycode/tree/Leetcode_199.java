package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_199 {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }

        // 层序遍历：每层最后一个出队的节点，就是从右边看到的节点
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.addLast(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int index = 0; index < levelSize; index++) {
                TreeNode node = queue.pollFirst();

                // 本层最后一个出队，即为右视图该层的值
                if (index == levelSize - 1) {
                    resultList.add(node.val);
                }

                if (node.left != null) {
                    queue.addLast(node.left);
                }
                if (node.right != null) {
                    queue.addLast(node.right);
                }
            }
        }

        return resultList;
    }
}
