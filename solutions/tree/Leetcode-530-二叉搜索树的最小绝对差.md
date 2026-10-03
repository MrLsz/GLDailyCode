# LeetCode 530 - Minimum Absolute Difference in BST（二叉搜索树的最小绝对差）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉搜索树的最小绝对差](https://leetcode.cn/problems/minimum-absolute-difference-in-bst/) |
| 类别 | 二叉树 / BST / DFS（中序） |
| 关联题目 | #98 验证二叉搜索树 · #230 二叉搜索树中第K小的元素 · #94 二叉树的中序遍历 |

---

## 题目描述

给定一个二叉搜索树的根节点 `root`，返回树中**任意两个不同节点值之间的最小差值**。差值为正数，数值上等于两值之差的绝对值。

示例：

```
示例 1：
输入：root = [4,2,6,1,3]
输出：1

示例 2：
输入：root = [1,0,48,null,null,12,49]
输出：1
```

约束：

- 树中节点数为 `n`
- `2 <= n <= 10^4`
- `0 <= Node.val <= 10^5`

## 解题思路

核心还是二叉搜索树最核心的那个性质：**BST 的中序遍历结果是一个严格升序序列**。左子树所有值小于根、右子树所有值大于根，按「左 → 根 → 右」的顺序访问，得到的序列天然从小到大排好。

题目要求的是「任意两个节点值之间的最小绝对差」。在一串已经排好序的数字里，最小差值**只会出现在相邻两个元素之间**——因为排序后，隔得越远差值越大，离得最近的邻居差值最小，没必要拿每个元素和其它所有元素两两比较。

所以整道题拆成两步：

1. 对整棵树做一次中序遍历，把所有值按升序收集进 `numList`；
2. 从下标 1 开始遍历，逐个计算 `numList[index] - numList[index - 1]`，用 `resultNum` 记录遇到的最小值。

因为 `numList` 是升序，`numList[index] >= numList[index - 1]` 恒成立，所以相邻差一定是非负的，直接相减即可，不用再取绝对值。

## 代码实现

```java
package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_530 {
    private List<Integer> numList = new ArrayList<>();

    public int getMinimumDifference(TreeNode root) {
        recursion(root);

        int resultNum = Integer.MAX_VALUE;
        for (int index = 1; index < numList.size(); index++) {
            resultNum = Math.min(resultNum, numList.get(index) - numList.get(index - 1));
        }

        return resultNum;
    }

    private void recursion(TreeNode node) {
        if (node == null) {
            return;
        }

        recursion(node.left);
        numList.add(node.val);
        recursion(node.right);
    }
}
```

复杂度：时间 O(n)（一次完整中序遍历，每个节点访问一次）；空间 O(n)（`numList` 存 n 个节点值，递归栈最坏 O(n)）。

## 关键点

1. **BST 中序 = 升序，最小绝对差只出现在相邻元素之间**：这是本题唯一需要抓住的性质。排序后任意两点差值一定不小于它们之间相邻差的最小值，所以只需扫描相邻差，不用两两比较，把 O(n^2) 降到 O(n)。
2. **升序保证了相减恒非负，不用取绝对值**：`numList.get(index) - numList.get(index - 1)` 一定是正数或 0，直接算差值即可。题目约束节点数 >= 2，序列至少有两个元素，循环一定至少执行一次。
3. **`resultNum` 初始化为 `Integer.MAX_VALUE`**：作为「当前最小值」的哨兵，保证第一次比较时一定能被真实差值覆盖，最后返回的就是全局最小相邻差。
4. **成员变量收集的注意点**：`numList` 是成员变量，同一个实例连续调用两次 `getMinimumDifference` 会累加旧结果。LeetCode 每个用例新建实例所以没问题，工程代码里要么先 `clear()` 要么改成局部变量。
