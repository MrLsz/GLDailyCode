# LeetCode 501 - Find Mode in Binary Search Tree（二叉搜索树中的众数）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉搜索树中的众数](https://leetcode.cn/problems/find-mode-in-binary-search-tree/) |
| 类别 | 二叉树 / BST / DFS（中序） |
| 关联题目 | #530 二叉搜索树的最小绝对差 · #98 验证二叉搜索树 · #94 二叉树的中序遍历 |

---

## 题目描述

给定一个含重复值的二叉搜索树（BST）的根节点 `root`，找出并返回 BST 中的所有众数（出现频率最高的元素）。如果树中有不止一个众数，可以按任意顺序返回。

示例：

```
示例 1：
输入：root = [1,null,2,2]
输出：[2]

示例 2：
输入：root = [0]
输出：[0]
```

约束：

- 树中节点数在 `[1, 10^4]` 范围内
- `-10^5 <= Node.val <= 10^5`

## 解题思路

这题要统计「出现次数最多的值」，直觉上会用 HashMap 统计每个值的频率，但那样需要 O(n) 的额外空间。这里有个更巧妙的做法，仍然是抓住 BST 最核心的性质：**中序遍历结果是一个升序序列**。

既然升序，**相同的值一定连续出现**。所以在中序遍历的过程中，只要维护「当前值 `curValue` 出现了多少次 `curCount`」，就能边遍历边统计频率，不需要 HashMap：

1. 中序遍历到某个节点，若它的值等于 `curValue`，说明连续重复，`curCount++`；否则说明遇到了新值，`curCount` 重置为 1、`curValue` 更新为当前值。
2. 同时动态维护众数：
   - 若 `curCount == maxCount`，说明当前值也是众数之一，追加进结果；
   - 若 `curCount > maxCount`，说明发现了更大的频率，清空之前的结果、更新 `maxCount`、把当前值记为唯一众数。

最后把 `resultList` 转成 `int[]` 返回。整体一次中序遍历 O(n) 搞定，空间 O(1)（递归栈除外）。

## 代码实现

```java
import java.util.*;

public class Leetcode_501 {
    private int curCount = 0;
    private int curValue = 0;
    private int maxCount = 0;
    private List<Integer> resultList = new ArrayList<>();

    public int[] findMode(TreeNode root) {
        dfs(root);
        return resultList.stream().mapToInt(Integer::intValue).toArray();
    }

    private void dfs(TreeNode node) {
        if (node == null) {
            return;
        }

        dfs(node.left);

        if (node.val == curValue) {
            curCount++;
        } else {
            curCount = 1;
            curValue = node.val;
        }

        if (curCount == maxCount) {
            resultList.add(node.val);
        }

        if (curCount > maxCount) {
            maxCount = curCount;
            resultList.clear();
            resultList.add(curValue);
        }

        dfs(node.right);
    }
}
```

复杂度：时间 O(n)（一次中序遍历）；空间 O(1)（只维护几个计数变量和结果列表，递归栈最坏 O(n)）。

## 关键点

1. **利用 BST 中序 = 升序，相同值连续**：这是能省掉 HashMap 的前提。因为相同值相邻，只需 `curValue` + `curCount` 两个变量就能统计每个值的出现次数。
2. **两个 `if` 是「追加」和「刷新」的关系**：`curCount == maxCount` 时把当前值追加进结果（众数可能多个）；`curCount > maxCount` 时说明之前的众数都作废，`clear()` 后记录新众数。两个 `if` 独立判断，不是 `else`，因为 `curCount` 先变到 `maxCount` 再可能超过它，两种更新都要处理。
3. **`maxCount` 是动态更新的历史最高频率**：只要发现更高的频率，就清空结果重记，保证 `resultList` 里始终是「当前已知的最高频元素」。
4. **中序遍历的位置**：统计逻辑放在 `dfs(node.left)` 和 `dfs(node.right)` 之间，即「左 → 根 → 右」，保证访问顺序是升序，相同值才连续。
