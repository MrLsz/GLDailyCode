package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_450 {
    public TreeNode deleteNode(TreeNode root, int key) {
        return recursion(root, key);
    }

    public TreeNode recursion(TreeNode node, int key) {
        if (node == null) {
            return null;
        }

        if (node.val > key) {
            node.left = recursion(node.left, key);
        } else if (node.val  < key) {
            node.right = recursion(node.right, key);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            }

            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            // 如果左右孩子都有值，在目标节点右侧进行寻找，找到最小的节点N，然后将目标节点的左侧孩子节点放在N的左侧
            TreeNode targetNode = node.right;
            while (targetNode.left != null) {
                targetNode = targetNode.left;
            }

            targetNode.left = node.left;
            return node.right;
        }

        return node;
    }
}
