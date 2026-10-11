package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.Node;

public class Leetcode_589 {
    public List<Integer> preorder(Node root) {
        List<Integer> resultList = new ArrayList<>();
        recursion(root, resultList);
        return resultList;
    }

    private void recursion(Node node, List<Integer> resultList) {
        if (node == null) {
            return;
        }

        resultList.add(node.val);
        for (int index = 0; index < node.children.size(); index++) {
            recursion(node.children.get(index), resultList);
        }
    }
}
