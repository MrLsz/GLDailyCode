# LeetCode 94 - Binary Tree Inorder Traversal（二叉树的中序遍历）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/binary-tree-inorder-traversal/ |
| 类别 | 二叉树 / DFS（递归） |
| 关联题目 | #98 验证二叉搜索树 · #102 层序遍历 · #104 最大深度 · #145 后序遍历 |

---

## 题目描述

给定一个二叉树的根节点 `root`，返回它的**中序**遍历结果。

### 示例

```
示例 1：
输入：root = [1,null,2,3]
输出：[1,3,2]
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

### 约束

- 树中节点数目在范围 `[0, 100]` 内
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：递归走「左 → 根 → 右」的固定顺序

中序遍历的定义是：对每个节点，先完整遍历其**左子树**，再访问**该节点本身**，最后遍历其**右子树**。递归天然适合表达这种「对每个节点重复同一规则」的结构。

**三种遍历的递归写法完全同构，唯一的区别是「访问节点」这一步插在哪个位置：**

| 遍历方式 | 递归顺序 | 访问节点时机 |
|----------|----------|--------------|
| 前序 | 根 → 左 → 右 | 进入节点先收集 |
| 中序 | 左 → 根 → 右 | 左子树递归完再收集 |
| 后序 | 左 → 右 → 根 | 两棵子树都递归完才收集 |

所以只要把 `resultList.add(node.val)` 放在 `traversal(node.left)` 和 `traversal(node.right)` **之间**，就是中序。

---

## 代码实现

### 思路

1. 成员变量 `resultList` 收集遍历结果，避免每层递归都传参
2. `traversal(node)` 递归三步：
   - 空节点直接返回（递归终止条件）
   - 先递归左子树 → 左子树所有节点收集完毕
   - 收集当前节点值 → 再递归右子树
3. 主方法调用 `traversal(root)` 后返回 `resultList`

### 代码

```java
import java.util.ArrayList;
import java.util.List;

public class Leetcode_94 {
    private List<Integer> resultList = new ArrayList<>();

    public List<Integer> inorderTraversal(TreeNode root) {
        traversal(root);
        return resultList;
    }

    private void traversal(TreeNode node) {
        if (node == null) {
            return;
        }
        traversal(node.left);
        resultList.add(node.val);
        traversal(node.right);
    }
}
```

### 复杂度

- **时间 O(n)**：每个节点恰好被访问一次，收集操作 O(1)
- **空间 O(n)**：递归调用栈深度等于树高，最坏情况（链状树）为 O(n)；`resultList` 存放结果本身不算额外空间

---

## 关键点

1. **易错点：`add` 的位置决定遍历类型** — `add` 写在两次递归之后（左 → 右 → 根）是**后序**，得到的结果对 #94 是错误答案。#94 要求 `add` 夹在两次递归**中间**。这行代码的位置是三种递归遍历唯一的区别点，写错位置是最常见的翻车原因。
2. **递归终止条件只有 `node == null`** — 空树、叶子节点的子节点都由这一个判断兜住，不需要额外特判根节点是否为空：`traversal(null)` 直接返回，`resultList` 保持空列表，恰好就是 `[]` 的正确输出。
3. **成员变量 vs 局部变量传参** — 用成员变量 `resultList` 让递归方法签名干净；代价是同一个对象连续调用两次 `inorderTraversal` 会**累加旧结果**。LeetCode 每个用例新建实例所以没事，但工程代码里要么每次调用前 `clear()`，要么改成局部变量逐层传递。
4. **中序遍历对 BST 的特殊意义** — 对二叉搜索树做中序遍历会得到**升序序列**（见 #98 验证二叉搜索树的正向应用），这也是中序在面试中出场率最高的原因。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#145](https://leetcode.cn/problems/binary-tree-postorder-traversal/) | 二叉树的后序遍历 | `add` 移到两次递归之后，其余代码完全相同 |
| [#144](https://leetcode.cn/problems/binary-tree-preorder-traversal/) | 二叉树的前序遍历 | `add` 移到两次递归之前，其余代码完全相同 |
| [#98](https://leetcode.cn/problems/validate-binary-search-tree/) | 验证二叉搜索树 | 中序遍历的正向应用：BST 中序结果必须严格升序 |
| [#102](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 二叉树的层序遍历 | 换成 BFS + 队列，按层收集而非深度递归 |
