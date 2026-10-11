# LeetCode 589 - N-ary Tree Preorder Traversal（N 叉树的前序遍历）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [N 叉树的前序遍历](https://leetcode.cn/problems/n-ary-tree-preorder-traversal/) |
| 类别 | N 叉树的遍历 |
| 关联题目 | #590 N 叉树的后序遍历 · #144 二叉树的前序遍历 · #559 N 叉树的最大深度 |

---

## 题目描述

给定一个 N 叉树，返回其节点值的前序遍历。N 叉树在输入中按层序遍历序列化表示，每组子节点由空值 `null` 分隔。

示例：

```
输入：root = [1,null,3,2,4,null,5,6]
输出：[1,3,5,6,2,4]
```

约束：

- 节点总数在 `[0, 10^4]` 范围内
- `0 <= Node.val <= 10^4`

## 解题思路

N 叉树的前序遍历和二叉树前序遍历「根 → 左 → 右」一脉相承，只是子节点从「两个」变成了「一个列表」，所以顺序就是「根 → 从左到右依次遍历每个孩子」。

`recursion` 的逻辑：

1. **`node == null` 返回**：空节点是递归出口；
2. **先访问根**：`resultList.add(node.val)`，前序的「根」位置在前；
3. **从左到右遍历孩子**：`for (int index = 0; index < node.children.size(); index++)` 按顺序递归每个子节点，保证输出顺序是「根 → 第 1 个子树的全部 → 第 2 个子树的全部 → …」。

对照 #144 二叉树前序，这里只是把「先左再右」换成「按 `children` 列表顺序遍历」，骨架完全一致。

## 代码实现

```java
import java.util.ArrayList;
import java.util.List;

import gldailycode.common.Node;

public class Leetcode_589 {
    public List<Integer> preorder(Node root) {
        List<Integer> resultList = new ArrayList<>();
        recursion(root, resultList);
        return resultList;
    }

    private void recursion(Node node, List<Integer> resultList) {
        if (node == null) {
            return;
        }

        resultList.add(node.val);
        for (int index = 0; index < node.children.size(); index++) {
            recursion(node.children.get(index), resultList);
        }
    }
}
```

复杂度：时间 O(n)（每个节点访问一次）；空间 O(h)（递归栈深度，最坏 O(n)）。

## 关键点

1. **先 `add(node.val)` 再遍历孩子**：前序的核心是「根在子树之前」，所以访问当前节点值的动作必须放在 `for` 循环之前；若放到循环之后，就变成后序遍历了。
2. **`for` 按 `children` 顺序遍历**：子节点有严格的从左到右顺序，直接按下标遍历即可，无需像二叉树那样显式区分左、右。
3. **`node == null` 返回而非报错**：叶子节点的 `children` 可能为空列表（也可能整棵树为空），递归出口要正确处理空节点。
4. **`resultList` 作为参数传递**：递归过程中共享同一个列表，避免每层新建列表再合并的额外开销。
