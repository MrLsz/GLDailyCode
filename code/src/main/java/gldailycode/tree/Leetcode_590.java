package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.Node;

public class Leetcode_590 {
    public List<Integer> postorder(Node root) {
        List<Integer> resultList = new ArrayList<>();
        recursion(root, resultList);
        return resultList;
    }

     private void recursion(Node node, List<Integer> resultList) {
        if (node == null) {
            return;
        }

        for (int index = 0; index < node.children.size(); index++) {
            recursion(node.children.get(index), resultList);
        }

        resultList.add(node.val);
    }
}
