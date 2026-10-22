# Leetcode-993-二叉树的堂兄弟节点

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉树的堂兄弟节点](https://leetcode.cn/problems/cousins-in-binary-tree/) |
| 类别 | Tree |
| 关联题目 | #104 二叉树的最大深度、#637 二叉树的层平均值、#111 二叉树的最小深度 |

---

## 题目描述

在二叉树中，根节点位于深度 `0` 处，每个深度为 `k` 的节点的子节点位于深度 `k + 1` 处。

如果二叉树的两个节点深度相同，但**父节点不同**，则它们是一对堂兄弟节点。

我们给出了具有唯一值的二叉树的根节点 `root`，以及树中两个不同节点的值 `x` 和 `y`。只有与值 `x` 和 `y` 对应的节点是堂兄弟节点时，才返回 `true`。否则，返回 `false`。

示例：

```
输入：root = [1,2,3,4], x = 4, y = 3
输出：false
```

```
输入：root = [1,2,3,null,4,null,5], x = 5, y = 4
输出：true
```

```
输入：root = [1,2,3,null,4], x = 2, y = 3
输出：false
```

约束：

- 二叉树的节点数介于 `2` 到 `100` 之间
- 每个节点的值都是唯一的、范围为 `1` 到 `100` 的整数

## 解题思路

堂兄弟节点的定义只有两个条件：**深度相同**且**父节点不同**。所以这题的本质就是「找出 x、y 两个节点的深度和父节点，然后比较」。用一次 DFS 同时把这两个信息记下来即可。

递归函数 `recursion(node, preNode, x, y, currentDepth)` 沿着树往下走，参数里带着「当前节点的父节点」和「当前深度」：

1. 空节点直接返回；
2. 若 `node.val == x`，记录 `xDepth = currentDepth`、`xPreNode = preNode`；
3. 若 `node.val == y`，记录 `yDepth = currentDepth`、`yPTreeNode = preNode`；
4. 只要 x、y 中还有没找到的（`xDepth == -1 || yDepth == -1`），就继续向左右子树递归，深度加一。

四个成员变量 `xDepth / yDepth / xPreNode / yPTreeNode` 分别存两个节点的深度和父节点，初始深度设为 `-1` 表示「还没找到」。最后判断 `xDepth == yDepth && xPreNode != yPTreeNode`：深度相等且父节点不是同一个（注意比较的是引用，不是值），两个条件同时成立才是堂兄弟。

这里的剪枝条件 `xDepth == -1 || yDepth == -1` 很关键：一旦两个节点都找到了，就不必再往下递归，省掉无谓的遍历。

复杂度：时间 O(n)（最坏遍历整棵树）；空间 O(h)（递归栈深度，最坏 O(n)）。

## 代码实现

```java
package gldailycode.tree;

import java.util.Map;

import gldailycode.common.TreeNode;

public class Leetcode_993 {

    private int xDepth = -1;
    private  TreeNode xPreNode = null;

    private int yDepth = -1;
    private TreeNode yPTreeNode = null;

    public boolean isCousins(TreeNode root, int x, int y) {
        recursion(root, null, x, y, 0);
        return xDepth == yDepth && xPreNode != yPTreeNode;
    }

    public void recursion(TreeNode node, TreeNode preNode, int x, int y, int currentDepth) {
        if (node == null) {
            return;
        }

        if (node.val == x) {
            xDepth = currentDepth;
            xPreNode = preNode;
        }

        if (node.val == y) {
            yDepth = currentDepth;
            yPTreeNode = preNode;
        }

        if (xDepth == -1 || yDepth == -1) {
            recursion(node.left, node, x, y,  currentDepth + 1);
            recursion(node.right, node, x, y, currentDepth + 1);
        }
    }
}
```

## 关键点

1. **两个条件缺一不可**：`xDepth == yDepth` 且 `xPreNode != yPTreeNode`。只判断深度相同会漏掉「同一父节点」的兄弟，只判断父节点不同会漏掉「不同深度」的跨层节点。
2. **父节点比较用引用而非值**：`xPreNode != yPTreeNode` 比较的是对象身份，不是 `val`。节点值唯一，但这里要判断的是「是不是同一个父节点」，用引用最直接。
3. **`currentDepth` 和 `preNode` 通过参数层层传递**：深度每递归一层加一，父节点就是「调用时的当前节点」，这样不用额外维护状态就能拿到每个节点的父节点信息。
4. **剪枝条件 `xDepth == -1 || yDepth == -1`**：两个节点都找到后就停止递归，避免不必要的遍历。初始值 `-1` 既标记「未找到」，也配合这个剪枝判断。
5. **根节点父节点传 `null`**：`root` 没有父节点，初次调用传 `null` 符合语义。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #104 | 二叉树的最大深度 | 同为沿树传递「深度」信息，本题额外携带父节点并比较两个节点 |
| #637 | 二叉树的层平均值 | 层序思路判断同层，堂兄弟可看作「同层且不同父」 |
| #111 | 二叉树的最小深度 | 深度信息的最小值场景，与本题的「深度相等」判断呼应 |
