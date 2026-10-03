# LeetCode 337 - House Robber III（打家劫舍 III）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [打家劫舍 III](https://leetcode.cn/problems/house-robber-iii/) |
| 类别 | 树形 DP |
| 关联题目 | #198 打家劫舍 · #213 打家劫舍 II |

---

## 题目描述

小偷又发现了一个新的可行窃地区。这个地区只有一个入口 `root`，除了 `root` 之外，每栋房子有且只有一个「父」房子与之相连。小偷意识到，如果**两个直接相连的房子（父节点和子节点）在同一晚被打劫，会自动报警**。

给定二叉树的 `root`，返回小偷在不触动警报的情况下能偷到的最大金额。

示例：

```
示例 1：
输入：root = [3,2,3,null,3,null,1]
输出：7
解释：偷 3(根) + 3(右子树左) + 1(右子树右) = 7

示例 2：
输入：root = [3,4,5,1,3,null,1]
输出：9
解释：偷 4 + 5 = 9
```

约束：

- 树中节点数在 `[1, 10^4]` 范围内
- `0 <= Node.val <= 10^4`

## 解题思路

这是 #198 打家劫舍（线性数组）的树上版本，核心约束一样：**相邻的不能一起偷**，只不过「相邻」从数组下标变成了父子节点。

关键思路是**树形 DP**：让每个节点向上返回两个状态，用数组 `result` 表示——

- `result[0]`：**不偷当前节点**时，以当前节点为根的子树能偷到的最大金额；
- `result[1]`：**偷当前节点**时，以当前节点为根的子树能偷到的最大金额。

这两个状态怎么算：

1. **不偷当前节点**：左右子树不受任何限制，各自取「偷 / 不偷」的较大值，然后相加。即 `result[0] = max(左不偷, 左偷) + max(右不偷, 右偷)`。
2. **偷当前节点**：左右子节点都不能偷（否则父-子相邻报警），所以只能取左右子树的 `result[0]`，再加当前节点值。即 `result[1] = 左不偷 + 右不偷 + node.val`。

采用**后序遍历**（先递归左右子树拿到结果，再算当前节点），自底向上，最后在根节点取 `max(result[0], result[1])` 就是答案。

## 代码实现

```java
public class Leetcode_337 {
    public int rob(TreeNode root) {
        int[] result = recursion(root);
        return Math.max(result[0], result[1]);
    }

    public int[] recursion(TreeNode node) {
        int[] result = new int[2];
        if (node == null) {
            return result;
        }

        int[] leftResult = recursion(node.left);
        int[] rightResult = recursion(node.right);

        // 不偷当前节点
        result[0] = Math.max(leftResult[0], leftResult[1]) + Math.max(rightResult[0], rightResult[1]);

        // 偷当前节点
        result[1] = leftResult[0] + rightResult[0] + node.val;

        return result;
    }
}
```

复杂度：时间 O(n)（每个节点访问一次）；空间 O(n)（递归栈深度，最坏退化成链 O(n)）。

## 关键点

1. **`result[0]` 和 `result[1]` 两个状态的含义**：`result[0]` 是「不偷本节点」的最大收益，`result[1]` 是「偷本节点」的最大收益。每个节点都返回这两个值，父节点据此决策。
2. **不偷当前节点时，左右子树各自取 `max`**：因为当前节点不偷，左（右）子树爱偷不偷都行，取它的 `max(result[0], result[1])` 即可。
3. **偷当前节点时，左右子树只能取 `result[0]`**：这是「不能偷直接相连」约束的直接体现——偷了父节点，子节点就不能偷，只能用子节点「不偷」的状态。
4. **后序遍历自底向上**：必须先拿到左右子树的 DP 结果才能算当前节点，所以递归顺序是「左 → 右 → 根」，和树形 DP 的套路一致。
