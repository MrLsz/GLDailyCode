package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_95 {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }

        return recursion(1, n);
    }

    private List<TreeNode> recursion(int begin, int end) {
        List<TreeNode> resultList = new ArrayList<>();
        if (begin > end) {
            resultList.add(null);
            return resultList;
        }

        for (int index = begin; index <= end; index++) {
            List<TreeNode> leftResultList = recursion(begin, index - 1);
            List<TreeNode> rightResultList = recursion(index + 1, end);

            for (TreeNode leftNode : leftResultList) {
                for (TreeNode rightNode : rightResultList) {
                    TreeNode node = new TreeNode(index);
                    node.left = leftNode;
                    node.right = rightNode;
                    resultList.add(node);
                }
            }
        }

        return resultList;
    }
}
