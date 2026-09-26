# LeetCode 230 - Kth Smallest Element in a BST（二叉搜索树中第K小的元素）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [二叉搜索树中第K小的元素](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) |
| 类别 | 二叉树 / BST / DFS（中序） |
| 关联题目 | #94 中序遍历 · #98 验证二叉搜索树 · #173 二叉搜索树迭代器 |

---

## 题目描述

给定一个二叉搜索树的根节点 `root` 和一个整数 `k`，返回树中**第 k 小**的元素（下标从 1 开始计数）。

示例：

```
示例 1：
输入：root = [3,1,4,null,2], k = 1
输出：1

示例 2：
输入：root = [5,3,6,2,4,null,null,1], k = 3
输出：3
```

约束：

- 树中节点数为 `n`
- `1 <= k <= n <= 10^4`
- `0 <= Node.val <= 10^4`

## 解题思路

核心是抓住二叉搜索树的一个关键性质：**BST 的中序遍历结果是一个严格升序序列**。因为对任意节点，其左子树所有值都小于它、右子树所有值都大于它，按「左 → 根 → 右」的中序顺序访问，天然就是从大到小（从小到大）排列好的。

既然中序遍历已经排好序，那么「第 k 小」就是升序序列里**下标 `k - 1`** 的那个元素——因为 k 是从 1 开始计数的，序列下标从 0 开始。

所以整道题拆成两步：

1. 对整棵树做一次中序遍历，把所有值按升序收集进 `resultList`；
2. 返回 `resultList.get(k - 1)`。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

public class Leetcode_230 {
    List<Integer> resultList = new ArrayList<>();

    public int kthSmallest(TreeNode root, int k) {
        recursion(root);
        if (resultList.size() < k || k <= 0) {
            return -1;
        }
        return resultList.get(k - 1);
    }

    public void recursion(TreeNode node) {
        if (node == null) {
            return;
        }
        recursion(node.left);
        resultList.add(node.val);
        recursion(node.right);
    }
}
```

复杂度：时间 O(n)（完整中序遍历整棵树，每个节点访问一次）；空间 O(n)（`resultList` 存 n 个节点值，递归栈最坏 O(n)）。

## 关键点

1. **BST 中序 = 升序，这是本题唯一需要记住的性质**：只要对二叉搜索树做中序遍历，得到的就是从小到大的序列，「第 k 小」直接取第 `k - 1` 个下标即可，不需要额外排序或维护堆。
2. **k 从 1 开始，下标从 0 开始**：所以是 `get(k - 1)` 而不是 `get(k)`，差 1 是最常见的 off-by-one 错误。
3. **边界判断 `size < k || k <= 0` 返回 -1**：题目保证 `1 <= k <= n`，这个分支正常不会触发，属于防御性写法，兜住 k 越界的情况，返回 -1 作为非法标记。
4. **成员变量收集的注意点**：`resultList` 是成员变量，同一个实例连续调用两次 `kthSmallest` 会累加旧结果。LeetCode 每个用例新建实例所以没问题，工程代码里要么先 `clear()` 要么改成局部变量。
