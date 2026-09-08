# Leetcode-113-路径总和II

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [路径总和 II](https://leetcode.cn/problems/path-sum-ii/) |
| 类别 | Tree |
| 关联题目 | #112 路径总和、#129 求根到叶数字之和、#257 二叉树的所有路径 |

---

## 题目描述

给你二叉树的根节点 `root` 和一个整数目标和 `targetSum`，找出所有**从根节点到叶子节点**路径总和等于给定目标和的路径。

**叶子节点**是指没有子节点的节点。

示例：

```
输入: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
输出: [[5,4,11,2],[5,8,4,5]]
```

```
输入: root = [1,2,3], targetSum = 5
输出: []
```

```
输入: root = [1,2], targetSum = 0
输出: []
```

约束：

- 树中节点总数在范围 `[0, 5000]` 内
- `-1000 <= Node.val <= 1000`
- `-1000 <= targetSum <= 1000`

## 解题思路

这是 #112 的升级版：#112 只判断「是否存在」，本题要「收集所有满足条件的路径」。

两者最本质的差别在**累积量的类型**：

| | #112 路径总和 | #113 路径总和 II |
|---|---|---|
| 要什么 | 是否存在（boolean） | 收集所有路径（List） |
| 累积量 | `int currentValue`（值传递） | `List<Integer> pathList`（引用传递） |
| 回溯 | 不需要（每层递归拿到自己的副本） | **必须显式回溯** |

`int` 是值传递，父节点把 `currentValue` 传下去后，子层怎么改都不影响父层的值，所以 #112 不需要回溯。但 `List` 是引用传递，所有递归层共享同一个 `pathList` 对象——不把加进去的节点删掉，路径就会越攒越长、串味到其他分支，所以 #113 必须显式回溯。

回溯的三段式：

1. **进节点**：`pathList.add(node.val)`，把当前节点压进路径；
2. **到叶子**：判断 `newCount == targetSum`，命中了就把当前路径拷贝进结果；
3. **出节点**：回溯，把当前节点从 `pathList` 里删掉。

这套「加进去 → 处理 → 删掉」的对称操作，就是回溯的通用模板。

## 代码实现

```java
package gldailycode.tree;

import java.util.ArrayList;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_113 {

    private List<List<Integer>> resultList = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        traversal(root, new ArrayList<>(), 0, targetSum);
        return resultList;
    }

    public void traversal(TreeNode node, List<Integer> pathList, int curCount, int targetSum) {
        if (node == null) {
            return;
        }

        // 进节点：把当前节点压进路径
        pathList.add(node.val);
        int newCount = curCount + node.val;

        // 到叶子：路径走完，判断是否命中
        if (node.left == null && node.right == null) {
            if (newCount == targetSum) {
                // 必须拷贝，pathList 后面还会被 remove，不拷贝会串味
                resultList.add(new ArrayList<>(pathList));
            }
            return;
        }

        if (node.left != null) {
            traversal(node.left, pathList, newCount, targetSum);
            // 出节点：左子节点回溯后删掉它
            pathList.remove(pathList.size() - 1);
        }

        if (node.right != null) {
            traversal(node.right, pathList, newCount, targetSum);
            // 出节点：右子节点回溯后删掉它
            pathList.remove(pathList.size() - 1);
        }
    }
}
```

复杂度：时间 O(n^2)（遍历每个节点 O(n)，但每个命中叶子都要拷贝整条路径，最坏情况下所有路径都命中时总拷贝长度 O(n^2)）；空间 O(n)（递归栈深度最坏 O(n)，`pathList` 长度最坏 O(n)）。

## 关键点

1. **`new ArrayList<>(pathList)` 拷贝不能省**：`pathList` 是引用传递，回溯时会不断 `remove`。如果直接 `resultList.add(pathList)`，结果列表里存的全是同一个引用，最后回溯完被删成空，输出的路径就全没了。拷贝一份快照才是「记录当时路径内容」的正确姿势。
2. **回溯的「删」必须和「加」配对**：每个节点进来 `add` 自己，等它的子节点递归返回后 `remove` 掉子节点的值。这题用户代码把 `remove` 放在父节点（子节点返回后删子节点），叶子分支 `return` 时不删自己、留给父节点删，整棵树这样对称地删下来，`pathList` 每时每刻都精确等于「根到当前节点」的路径。
3. **判断仍必须落在叶子上**：和 #112 完全一样，`newCount == targetSum` 只能写在 `node.left == null && node.right == null` 分支里，中途相等不能提前收集——路径定义为「根到叶」。
4. **空树返回空列表**：`root == null` 时 `traversal` 直接 `return`，`resultList` 保持初始的空 `ArrayList`，最终返回 `[]`，符合「空树没有任何路径」的语义。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #112 | 路径总和 | 只判断「是否存在」，累积量用 int 值传递、无需回溯；本题升级为收集所有路径 |
| #129 | 求根到叶数字之和 | 同款自顶向下携带，累积量从「和」换成「拼接数字」（`cur * 10 + val`） |
| #257 | 二叉树的所有路径 | 收集全部根到叶路径字符串，本题的「热身版」 |
