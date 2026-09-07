package gldailycode.tree;

import java.util.List;

class Node {
    public int val;
    public List<Node> children;
}

public class Leetcode_559 {
    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }

        int childrenMaxDepth = 0;
        if (root.children != null) {
            for (int index = 0; index < root.children.size(); index++) {
                childrenMaxDepth = Math.max(childrenMaxDepth, maxDepth(root.children.get(index)));
            }
        }

        return childrenMaxDepth + 1;
    }
}
