# LeetCode 101 - Symmetric Tree（对称二叉树）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/symmetric-tree/ |
| 类别 | 二叉树 / DFS（递归） |
| 关联题目 | #100 相同的树 · #226 翻转二叉树 · #104 最大深度 |

---

## 题目描述

给你一个二叉树的根节点 `root`，检查它是否轴对称。

### 示例

```
示例 1：
输入：root = [1,2,2,3,4,4,3]
输出：true
解释：
        1
       / \
      2   2
     / \ / \
    3  4 4  3
左右子树镜像对称。

示例 2：
输入：root = [1,2,2,null,3,null,3]
输出：false
解释：
        1
       / \
      2   2
       \    \
       3    3
第二个 2 的镜像位置没有左孩子 3，不对称。
```

### 约束

- 树中节点数目在范围 `[1, 1000]` 内
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：把「轴对称」转化为「左右子树互为镜像」，递归比较

一棵树轴对称 ⟺ 它的**左子树和右子树互为镜像**。而「互为镜像」可以递归定义：两棵树镜像 ⟺

1. 根节点值相等
2. **左边的左子树** 与 **右边的右子树** 镜像
3. **左边的右子树** 与 **右边的左子树** 镜像

注意比较方向是**交叉**的：外侧对外侧（left.left ↔ right.right），内侧对内侧（left.right ↔ right.left）——这正是与 #100「相同的树」（同侧对同侧）唯一的不同。

**递归终止分三种情况：**

| leftNode | rightNode | 结论 |
|----------|-----------|------|
| null | null | 对称，`true` |
| 一边 null，一边非 null | | 结构不对称，`false` |
| 都非 null | | 值相等 **且** 两对交叉子问题都对称 |

---

## 代码实现

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_101 {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }

        return traversal(root.left, root.right);
    }

    public boolean traversal(TreeNode leftNode, TreeNode rightNode) {
        if (leftNode == null && rightNode == null) {
            return true;
        }

        if (leftNode != null && rightNode != null) {
            return leftNode.val == rightNode.val &&
                traversal(leftNode.left, rightNode.right) &&
                traversal(leftNode.right, rightNode.left);
        }

        return false;
    }
}
```

### 复杂度

- **时间 O(n)**：每个节点最多被访问一次（成对比较）
- **空间 O(h)**：递归栈深度等于树高，最坏情况（链状树）为 O(n)

---

## 关键点

1. **易错点：`root == null` 应返回 `true`**——空树按定义是对称的（本题约束节点数 ≥ 1 不会触发该分支，但语义必须是对的）。原代码写 `return false`，已修正。
2. **比较方向是「交叉」不是「同侧」**：`traversal(leftNode.left, rightNode.right)`、`traversal(leftNode.right, rightNode.left)`。写成同侧对比（left.left ↔ right.left）就变成了 #100 判断「相同的树」，两题只差这一处方向。
3. **三个分支的覆盖关系**：`双 null → true`、`双非 null → 递归`、`一 null 一非 null → false`。第二个 `if` 把「都非 null」单独拎出来后，走到最后 `return false` 的必然是「一边 null 一边非 null」的情况，逻辑闭环不漏。
4. **递归函数比较的是「两棵子树」而非「一个节点」**：主方法入口传入 `root.left` 和 `root.right` 一对节点，之后每一层递归处理的都是一对节点，不要误写成对单棵子树自比较。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#100](https://leetcode.cn/problems/same-tree/) | 相同的树 | 同款递归框架，比较方向改为**同侧对同侧**（left.left ↔ right.left） |
| [#226](https://leetcode.cn/problems/invert-binary-tree/) | 翻转二叉树 | 镜像的构造版：交换每个节点的左右孩子 |
| [#104](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 二叉树的最大深度 | 单棵子树的后序递归，不需要成对比较 |
