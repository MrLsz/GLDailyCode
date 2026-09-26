# LeetCode 144 - Binary Tree Preorder Traversal（二叉树的前序遍历）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉树的前序遍历](https://leetcode.cn/problems/binary-tree-preorder-traversal/) |
| 类别 | 二叉树 / DFS（递归） |
| 关联题目 | #94 中序遍历 · #145 后序遍历 · #102 层序遍历 |

---

## 题目描述

给定一个二叉树的根节点 `root`，返回它的**前序**遍历结果。

示例：

```
示例 1：
输入：root = [1,null,2,3]
输出：[1,2,3]
解释：
    1
     \
      2
     /
    3

示例 2：
输入：root = []
输出：[]

示例 3：
输入：root = [1]
输出：[1]
```

约束：

- 树中节点数目在范围 `[0, 100]` 内
- `-100 <= Node.val <= 100`

## 解题思路

前序遍历的定义是：对每个节点，先访问**该节点本身**，再完整遍历其**左子树**，最后遍历其**右子树**。递归天然适合表达这种「对每个节点重复同一规则」的结构。

三种深度优先遍历的递归写法完全同构，唯一的区别是「访问节点」这一步插在哪个位置：

| 遍历方式 | 递归顺序 | 访问节点时机 |
|----------|----------|--------------|
| 前序 | 根 → 左 → 右 | 进入节点先收集 |
| 中序 | 左 → 根 → 右 | 左子树递归完再收集 |
| 后序 | 左 → 右 → 根 | 两棵子树都递归完才收集 |

所以只要把 `resultList.add(node.val)` 放在 `recursion(node.left)` 和 `recursion(node.right)` **之前**，就是前序。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

public class Leetcode_144 {
    private List<Integer> resultList = new ArrayList<>();

    public List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) {
            return resultList;
        }
        recursion(root);
        return resultList;
    }

    public void recursion(TreeNode node) {
        if (node == null) {
            return;
        }
        resultList.add(node.val);
        recursion(node.left);
        recursion(node.right);
    }
}
```

复杂度：时间 O(n)（每个节点恰好被访问一次）；空间 O(n)（递归调用栈深度等于树高，最坏情况链状树为 O(n)，`resultList` 存放结果本身不算额外空间）。

## 关键点

1. **`add` 的位置决定遍历类型**：`resultList.add(node.val)` 写在两次递归**之前**是前序；夹在中间是中序（见 #94），写在最后是后序（见 #145）。这一行代码的位置是三种递归遍历唯一的区别点，写错位置是最常见的翻车原因。
2. **递归终止条件只有 `node == null`**：空树、叶子节点的子节点都由这一个判断兜住。主方法里对 `root == null` 提前返回，`recursion(null)` 里直接 `return`，两层判断都不会漏掉空输入。
3. **成员变量 vs 局部变量传参**：用成员变量 `resultList` 让递归方法签名干净；代价是同一个对象连续调用两次 `preorderTraversal` 会**累加旧结果**。LeetCode 每个用例新建实例所以没事，但工程代码里要么每次调用前 `clear()`，要么改成局部变量逐层传递。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #94 | 二叉树的中序遍历 | `add` 移到两次递归中间，其余代码完全相同 |
| #145 | 二叉树的后序遍历 | `add` 移到两次递归之后，其余代码完全相同 |
| #102 | 二叉树的层序遍历 | 换成 BFS + 队列，按层收集而非深度递归 |
