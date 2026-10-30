# Leetcode-1448-统计二叉树中好节点的数目

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [统计二叉树中好节点的数目](https://leetcode.cn/problems/count-good-nodes-in-binary-tree/) |
| 类别 | Tree |
| 关联题目 | #98 验证二叉搜索树、#112 路径总和、#124 二叉树中的最大路径和 |

---

## 题目描述

给你一棵根为 `root` 的二叉树，请你返回二叉树中**好节点**的数目。

「好节点」X 定义为：从根到该节点 X 所经过的路径中，没有任何节点的值大于 X 的值。

示例：

```
输入：root = [3,1,4,3,null,1,5]
输出：4
解释：好节点为 3、1、4、5（图中 1 虽然比根 3 小，但路径 3→1 中没有大于 1 的节点，所以是好节点）。
```

```
输入：root = [3,3,null,4,2]
输出：3
解释：好节点为 3、3、4。
```

```
输入：root = [1]
输出：1
```

约束：

- 二叉树中节点数目范围是 `[1, 10^5]`
- 每个节点权值的范围是 `[-10^4, 10^4]`

## 解题思路

「好节点」的判断标准是：**从根到当前节点的路径上，最大节点值不超过当前节点值**。等价地说，只要当前节点的值大于等于路径上出现过的最大值，它就是好节点。

这个「路径上的最大值」天然适合在深度优先遍历里往下传递——每走一层，把「从根到这里为止的最大值」作为参数带给子节点，子节点拿它和自己的值比较即可。具体做法：

1. 用一个变量 `preMaxValue` 记录「从根到当前节点路径上的最大值」；
2. 当前节点若满足 `preMaxValue <= node.val`，说明路径上没有节点比它大，是**好节点**；
3. 更新 `newPreMaxValue = Math.max(preMaxValue, node.val)`，继续把新的最大值传给左右子节点递归；
4. 好节点计数 = 左子树好节点数 + 右子树好节点数 +（当前节点是好节点则加 1）。

根节点没有父节点，路径上只有它自己，所以根节点永远是「好节点」——实现里用 `root.val` 作为初始 `preMaxValue`，恰好让根节点满足 `preMaxValue <= node.val`（等号成立）。

以 `[3,1,4,3,null,1,5]` 为例：根 3 的 preMax 初始为 3，`3<=3` 成立是好节点；左子 1 的 preMax 是 3，`3<=1` 不成立，不是好节点；右子 4 的 preMax 是 3，`3<=4` 成立，是好节点；4 的右子 5 的 preMax 是 4，`4<=5` 成立，是好节点；左子 3 的 preMax 是 3，`3<=3` 成立，是好节点。共 4 个好节点。

复杂度：时间 O(n)（每个节点访问一次）；空间 O(h)（递归栈深度，最坏退化为链表时 O(n)）。

## 代码实现

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_1448 {

   
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int preMax = root.val;
        return calculateGoodNodesCount(root, preMax);
    }

    public int calculateGoodNodesCount(TreeNode node, int preMaxValue) {
        if (node == null) {
            return 0;
        }

        boolean isGoodNode = preMaxValue <= node.val;
        int newPreMaxValue = Math.max(preMaxValue, node.val);

        int childCount = calculateGoodNodesCount(node.left, newPreMaxValue) + calculateGoodNodesCount(node.right, newPreMaxValue);
        if (isGoodNode) {
            return childCount + 1;
        } else {
            return childCount;
        }
    }
}
```

## 关键点

1. **「路径最大值」作为递归参数往下传**：这是本题的灵魂。判断好节点不需要回溯整条路径，只要知道「从根到这里为止的最大值」即可，用参数 `preMaxValue` 一路传递，省去显式维护路径或栈。
2. **根节点必然是好节点**：`goodNodes` 里把 `preMax` 初始化为 `root.val`，根节点比较时 `preMaxValue <= node.val` 等号成立，自然计入。
3. **先算 `isGoodNode` 再更新最大值**：判断用的是「不含当前节点的历史最大值」，所以要先比较、后 `Math.max`。顺序反了会把自己也算进比较，导致误判。
4. **子节点复用同一个 `newPreMaxValue`**：左右子树共享更新后的最大值，保证每个分支都基于相同的路径最大值继续向下。
5. **空节点返回 0**：递归基准情形，`calculateGoodNodesCount(null, ...)` 直接归 0，配合 `childCount + 1` 累加得到正确计数。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #98 | 验证二叉搜索树 | 同样在递归中传递「上下界」约束，本题只传最大值、判断条件更简单 |
| #112 | 路径总和 | 同为「沿路径传递状态并做判断」的树递归题，本题传递的是最大值而非累加和 |
| #124 | 二叉树中的最大路径和 | 同属「路径上的统计信息」问题，一个是计数、一个是求最值 |
