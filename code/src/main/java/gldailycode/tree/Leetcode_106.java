package gldailycode.tree;

import java.util.HashMap;
import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_106 {

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer, Integer> inorderMap = new HashMap<>();
        for (int index = 0; index < inorder.length; index++) {
            inorderMap.put(inorder[index],  index);
        }

        return recursion(
            inorder, 0,
            inorder.length - 1, 
            postorder, 
            0,
            postorder.length - 1,
            inorderMap
        );
    }

    public TreeNode recursion(
        int[] inorder,
        int inorderStart,
        int inorderEnd,
        int[] postorder,
        int postorderStart,
        int postorderEnd,
        Map<Integer, Integer> inorderMap
    ) {
            if (inorderStart > inorderEnd || postorderStart > postorderEnd) {
                return null;
            }

            int midNumber = postorder[postorderEnd];
            int inorderIndex = inorderMap.getOrDefault(midNumber, -1);
            if (inorderIndex == -1) {
                return null;
            }


            int leftSize = inorderIndex - inorderStart;
            TreeNode node = new TreeNode(midNumber);
            node.left = recursion(inorder, inorderStart, inorderIndex - 1, postorder, postorderStart, postorderStart + leftSize - 1, inorderMap);
            node.right = recursion(inorder, inorderIndex + 1, inorderEnd, postorder, postorderStart + leftSize, postorderEnd - 1, inorderMap);
            return node;

    }
}
