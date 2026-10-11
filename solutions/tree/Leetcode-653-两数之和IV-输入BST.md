# LeetCode 653 - Two Sum IV - Input is a BST（两数之和 IV - 输入 BST）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [两数之和 IV - 输入 BST](https://leetcode.cn/problems/two-sum-iv-input-is-a-bst/) |
| 类别 | 二叉搜索树（BST） |
| 关联题目 | #1 两数之和 · #700 二叉搜索树中的搜索 · #938 二叉搜索树的范围和 |

---

## 题目描述

给定一个二叉搜索树 `root` 和一个目标结果 `k`，如果 BST 中存在两个元素且它们的和等于给定的目标结果，则返回 `true`。

示例：

```
示例 1：
输入：root = [5,3,6,2,4,null,7], k = 9
输出：true

示例 2：
输入：root = [5,3,6,2,4,null,7], k = 28
输出：false
```

约束：

- 节点数在 `[1, 10^4]` 范围内
- `-10^4 <= Node.val <= 10^4`
- 树中的值互不相同

## 解题思路

本质就是 #1 两数之和的「哈希表」解法，只不过数据从数组换成了二叉树——把整棵树遍历一遍，用 `HashSet` 记录已经走过的节点值，边走边查配对。

`recursion` 的逻辑：

1. **`node == null` 返回 `false`**：空节点无值，是递归出口；
2. **查配对 `recordSet.contains(k - node.val)`**：当前节点值是 `node.val`，如果 `k - node.val` 已经在 `recordSet` 里，说明之前遍历到过一个值，两者相加正好等于 `k`，立即返回 `true`；
3. **记录当前值**：`recordSet.add(node.val)`，把当前值塞进集合供后续节点配对；
4. **继续遍历左右子树**：`recursion(node.right, ...) || recursion(node.left, ...)`，左右子树任一找到配对即 `true`。

值得注意：这里**没有用到 BST「有序」的性质**——它把 BST 当成普通二叉树在遍历，用哈希表做「两数之和」。好处是代码简单直观，复杂度也是 O(n)；代价是放弃了 BST 有序性本可带来的 O(h) 空间优化（中序 + 双指针可做到 O(h) 空间），但作为「两数之和」的通用解完全正确。遍历先右后左还是先左后右不影响结果，因为最终每个节点都会被访问到一次。

## 代码实现

```java
import java.util.HashSet;
import java.util.Set;

import gldailycode.common.TreeNode;

public class Leetcode_653 {
    public boolean findTarget(TreeNode root, int k) {
        return recursion(root, k, new HashSet<>());
    }

    public boolean recursion(TreeNode node, int k, Set<Integer> recordSet) {
        if (node == null) {
            return false;
        }

        if (recordSet.contains(k - node.val)) {
            return true;
        }

        recordSet.add(node.val);

        return recursion(node.right, k, recordSet) || recursion(node.left, k, recordSet);
    }
}
```

复杂度：时间 O(n)（每个节点访问一次）；空间 O(n)（`recordSet` 最多存 n 个值 + 递归栈 O(h)）。

## 关键点

1. **查配对在「记录自己」之前**：必须先查 `recordSet.contains(k - node.val)` 再 `add(node.val)`。如果顺序反了，单节点值为 `k/2` 时会把自己和自己配成一对（`k - val == val`），导致误判为 `true`。
2. **`recordSet` 是共享的**：它跨递归层传递（作为参数一路传下去），记录的是「到目前为止走过的所有节点值」，这样才能让不同分支、不同层的两个节点互相配对。
3. **`||` 短路**：左右子树任一找到配对就返回 `true`，不再继续下探，避免无谓遍历。
4. **无需依赖 BST 有序性**：这题用哈希表把它当普通树处理即可，写法和 #1 两数之和一脉相承。
