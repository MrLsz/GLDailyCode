# LeetCode 95 — 不同的二叉搜索树 II

## 题目链接

<https://leetcode.cn/problems/unique-binary-search-trees-ii/>

## 题目描述

给定一个整数 `n`，返回所有由 `1` 到 `n` 为节点值组成的、结构互不相同的二叉搜索树（BST）。`n` 为 0 时返回空列表。

## 解题思路

这是典型的分治 + 回溯：一棵 BST 由「根 + 左子树 + 右子树」构成，而左子树取值区间和右子树取值区间天然分开，可以递归构造。

递归函数 `recursion(begin, end)` 返回区间 `[begin, end]` 能构成的所有 BST：

1. **终止**：`begin > end` 表示空区间，返回 `[null]`（注意是「含一个 null 的列表」，这样上层笛卡尔积时「左空 + 右空」能正常拼出一棵树）；
2. **枚举根**：`index` 从 `begin` 到 `end`，每个 `index` 都当一次根；
3. **递归左右**：`recursion(begin, index - 1)` 得到所有左子树，`recursion(index + 1, end)` 得到所有右子树；
4. **笛卡尔积拼装**：每个左子树 × 每个右子树，组合成一个以 `index` 为根的新节点，加入结果。

入口 `n == 0` 特判返回空列表（区别于 `n > 0` 时必然至少一棵树）。

## 代码

```java
package gldailycode.backtrack;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_95 {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }

        return recursion(1, n);
    }

    private List<TreeNode> recursion(int begin, int end) {
        List<TreeNode> resultList = new ArrayList<>();
        if (begin > end) {
            resultList.add(null);
            return resultList;
        }

        for (int index = begin; index <= end; index++) {
            List<TreeNode> leftResultList = recursion(begin, index - 1);
            List<TreeNode> rightResultList = recursion(index + 1, end);

            for (TreeNode leftNode : leftResultList) {
                for (TreeNode rightNode : rightResultList) {
                    TreeNode node = new TreeNode(index);
                    node.left = leftNode;
                    node.right = rightNode;
                    resultList.add(node);
                }
            }
        }

        return resultList;
    }
}
```

## 关键点

- `begin > end` 返回 `[null]` 而不是空列表，是让「空左/空右」能参与笛卡尔积的关键，否则会漏掉「无左子树」或「无右子树」的结构。
- 枚举根 + 左右笛卡尔积，天然保证每棵树都是合法的 BST（左区间值都小于根、右区间值都大于根）。
- `n` 个节点能构造的 BST 数量是卡特兰数 `C_n`，`n=3` 时为 5 棵。
- 复杂度：结果数即卡特兰数 C_n，时间复杂度与结果数同阶（O(C_n)），空间 O(n)（递归栈）。
