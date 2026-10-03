# LeetCode 404 - Sum of Left Leaves（左叶子之和）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [左叶子之和](https://leetcode.cn/problems/sum-of-left-leaves/) |
| 类别 | 二叉树 / DFS |
| 关联题目 | #112 路径总和 · #113 路径总和 II · #257 二叉树的所有路径 |

---

## 题目描述

给定二叉树的根节点 `root`，返回所有**左叶子**节点值之和。

「左叶子」指：既是某个节点的左孩子，同时自己又是叶子节点（左右孩子都为空）。

示例：

```
示例 1：
输入：root = [3,9,20,null,null,15,7]
输出：24
解释：左叶子有两个——9 和 15，所以 9 + 15 = 24

示例 2：
输入：root = [1]
输出：0
```

约束：

- 节点数在 `[1, 1000]` 范围内
- `-1000 <= Node.val <= 1000`

## 解题思路

这题的坑在于「左叶子」的判断：一个节点是不是左叶子，不能只看它自己，还要知道它是「父节点的左孩子还是右孩子」。所以递归时要把「当前节点是不是左孩子」这个信息带下去。

做法是在递归函数上加一个布尔参数 `isLeftNode`：

1. **进入递归时标记方向**：从左子树递归时传 `true`（`recursion(node.left, true)`），从右子树递归时传 `false`（`recursion(node.right, false)`）；
2. **叶子节点单独处理**：当 `node.left == null && node.right == null` 时，说明这是个叶子，此时再看 `isLeftNode`——是左孩子就返回 `node.val`，是右孩子就返回 0；
3. **非叶子继续向下累加**：左右子树的返回值相加，就是整棵树的左叶子之和。

根节点本身传 `false`，因为根既不是左孩子也不是右孩子，不参与累加。

## 代码实现

```java
import gldailycode.common.TreeNode;

public class Leetcode_404 {
    public int sumOfLeftLeaves(TreeNode root) {
        return recursion(root, false);
    }

    private int recursion(TreeNode node, boolean isLeftNode) {
        if (node == null) {
            return 0;
        }

        if (node.left == null && node.right == null) {
            if (isLeftNode) {
                return node.val;
            } else {
                return 0;
            }
        }

        return recursion(node.left, true) + recursion(node.right, false);
    }
}
```

复杂度：时间 O(n)（每个节点访问一次）；空间 O(h)（递归栈深度，最坏退化成链表时 O(n)）。

## 关键点

1. **`isLeftNode` 是本题的钥匙**：单看节点值判断不了「是不是左叶子」，必须靠父节点在递归时把「你是左孩子还是右孩子」这个信息传下去，所以函数签名里要有这个布尔参数。
2. **叶子 + 左孩子 两个条件同时成立才算**：`node.left == null && node.right == null` 判断叶子，`isLeftNode` 判断方向，两者缺一不可。右叶子即使值再大也不累加。
3. **根节点传 `false`**：根节点没有父节点，不属于左孩子，初始调用 `recursion(root, false)` 就把它排除在累加之外。
4. **递归方向与标记严格对应**：`node.left` 配 `true`、`node.right` 配 `false`，方向不能写反，否则左叶子和右叶子会互换。
