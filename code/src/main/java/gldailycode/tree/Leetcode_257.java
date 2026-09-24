package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_257 {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> resultList = new ArrayList<>();
        recursion(root, new ArrayList<>(), resultList);
        return resultList;
    }

    // 回溯：pathList 记录「根到当前节点」的路径，走到叶子时拼成字符串
    private void recursion(TreeNode node, List<Integer> pathList, List<String> resultList) {
        if (node == null) {
            return;
        }

        // 当前节点入路径
        pathList.add(node.val);

        // 叶子节点：把整条路径拼成 "1->2->3" 形式
        if (node.left == null && node.right == null) {
            StringBuilder path = new StringBuilder();
            for (int i = 0; i < pathList.size(); i++) {
                if (i > 0) {
                    path.append("->");
                }
                path.append(pathList.get(i));
            }
            resultList.add(path.toString());
        } else {
            // 非叶子：递归左右子树
            if (node.left != null) {
                recursion(node.left, pathList, resultList);
            }
            if (node.right != null) {
                recursion(node.right, pathList, resultList);
            }
        }

        // 回溯：当前节点出路径，回到父节点继续走别的分支
        pathList.remove(pathList.size() - 1);
    }
}
