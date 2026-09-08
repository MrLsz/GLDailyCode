# Leetcode-617-合并二叉树

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [合并二叉树](https://leetcode.cn/problems/merge-two-binary-trees/) |
| 类别 | Tree |
| 关联题目 | #100 相同的树、#226 翻转二叉树、#951 翻转等价二叉树 |

---

## 题目描述

给你两棵二叉树 `root1` 和 `root2`。

想象当你将其中一棵覆盖到另一棵之上时，两棵树上的一些节点将会重叠（而另一些不会）。你需要将这两棵树合并成一棵新二叉树。合并的规则是：如果两个节点重叠，那么将这两个节点的值相加作为合并后节点的新值；否则，不为 null 的节点将直接作为新二叉树的节点。

返回合并后的二叉树。合并过程必须从两个树的根节点开始。

示例：

```
输入: root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
输出: [3,4,5,5,4,null,7]
```

```
输入: root1 = [1], root2 = [1,2]
输出: [2,2]
```

约束：

- 两棵树中的节点数目在范围 `[0, 2000]` 内
- `-10^4 <= Node.val <= 10^4`

## 解题思路

这是一道「两棵树同步遍历」的前序递归题，核心就是三个分支：

1. `root1` 为空 → 返回 `root2`（root1 没有的节点，直接把 root2 的整棵子树接上）；
2. `root2` 为空 → 返回 `root1`（同理）；
3. 两棵都不空 → 新建节点，值为 `root1.val + root2.val`，再递归合并左子树、右子树。

前序遍历的顺序「先合并根、再合并左、再合并右」正好符合「从根节点开始合并」的要求。

## 代码实现

```java
class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        // 其中一棵为空，直接返回另一棵（连同整棵子树接上）
        if (root1 == null) {
            return root2;
        }
        if (root2 == null) {
            return root1;
        }

        // 两棵都不空：值相加作为新节点，递归合并左右子树
        TreeNode newNode = new TreeNode(root1.val + root2.val);
        newNode.left = mergeTrees(root1.left, root2.left);
        newNode.right = mergeTrees(root1.right, root2.right);
        return newNode;
    }
}
```

复杂度：时间 O(min(m, n))（`m`、`n` 为两棵树的节点数，只有两棵都非空的节点才会继续递归）；空间 O(h)（递归栈深度，`h` 为合并后树的高度）。

## 关键点

1. **两个 base case 的顺序和语义**：`root1 == null` 返回 `root2`、`root2 == null` 返回 `root1`，都是「空树直接接上另一棵的整棵子树」——此时不用再往下递归，因为另一棵的子树已经是完整结构了。
2. **新建节点而不是原地修改**：合并结果是「一棵新二叉树」，所以用 `new TreeNode(root1.val + root2.val)` 构造，不污染输入的 `root1` / `root2`。
3. **前序（根左右）**：先处理当前节点，再递归左、右子树，与「从根节点开始合并」的题意一一对应。
4. **同步遍历两棵树**：`mergeTrees(root1.left, root2.left)` 和 `mergeTrees(root1.right, root2.right)` 保持两棵树指针同步移动，这是双树递归题的通用套路。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #100 | 相同的树 | 同为两棵树同步递归，但只「判断」是否相同（返回 boolean），本题「合并构造」新树（返回 TreeNode） |
| #226 | 翻转二叉树 | 单棵树递归重构节点，本题升级为两棵树同步合并 |
| #951 | 翻转等价二叉树 | 双树递归判断是否翻转等价，base case 的对称处理与本题一致 |
