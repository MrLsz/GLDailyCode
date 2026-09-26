# LeetCode 103 - Binary Tree Zigzag Level Order Traversal（二叉树的锯齿形层序遍历）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [二叉树的锯齿形层序遍历](https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/) |
| 类别 | 树 / 层序遍历 |
| 关联题目 | #102 层序遍历、#199 二叉树的右视图、#107 二叉树的层序遍历 II |

---

## 题目描述

给你二叉树的根节点 `root`，返回其节点值的锯齿形层序遍历。即先从左往右，再从右往左进行下一层遍历，以此类推，层与层之间交替进行。

### 示例

```
输入：root = [3,9,20,null,null,15,7]
输出：[[3],[20,9],[15,7]]
```

```
输入：root = [1]
输出：[[1]]
```

```
输入：root = []
输出：[]
```

### 约束

- 树中节点数目在 `[0, 2000]` 内
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：层序遍历 + 按层奇偶反转

锯齿形遍历和普通层序遍历（#102）唯一区别就是：**奇数层（从第 0 层起数）的结果要倒过来**。所以直接在 #102 的 BFS 层序遍历上加一个「当前层要不要反转」的标记即可，BFS 的骨架完全不动。

具体做法：

1. 用一个 `boolean reverseFlag` 记录当前层是否需要反转，初始 `false`（第 0 层从左到右，不反转）；
2. 每层照样正常收集 `levelValues`（从左到右）；
3. 如果 `reverseFlag` 为 `true`，就把 `levelValues` 原地反转；
4. 加入结果后，翻转 `reverseFlag`，进入下一层。

关键在于：**反转只发生在「收集完本层」之后**，而 BFS 的入队顺序始终是左子树、右子树，从不改变。入队顺序稳定，才能保证下一层拿到的仍然是正确的从左到右顺序，再去反转它。

### 推演（示例 1：root = [3,9,20,null,null,15,7]）

```text
第 0 层 reverseFlag=false：收集 [3]，不反转 -> [[3]]，flag 翻为 true
第 1 层 reverseFlag=true ：收集 [9,20]，反转 -> [20,9]，flag 翻为 false
第 2 层 reverseFlag=false：收集 [15,7]，不反转 -> [15,7]

结果 = [[3],[20,9],[15,7]]
```

---

## 代码实现

### 思路

1. 空树直接返回空列表；
2. 用 `ArrayDeque` 作队列，`reverseFlag` 作反转标记；
3. 每层用 `queue.size()` 定界，`pollFirst` 出队收集 `levelValues`，同时把孩子 `addLast` 入队；
4. `reverseFlag` 为真时 `Collections.reverse(levelValues)` 反转，再入结果，最后翻转标记。

### 代码

```java
package gldailycode.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

import gldailycode.common.TreeNode;

public class Leetcode_103 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }

        // 层序遍历基础上，用 reverseFlag 控制奇数层（从 0 起数）反转
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.addLast(root);

        boolean reverseFlag = false;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> levelValues = new ArrayList<>();
            for (int index = 0; index < levelSize; index++) {
                TreeNode node = queue.pollFirst();
                levelValues.add(node.val);

                if (node.left != null) {
                    queue.addLast(node.left);
                }
                if (node.right != null) {
                    queue.addLast(node.right);
                }
            }

            // 奇数层（第 1、3、5… 层）要求从右往左，把本层结果原地反转
            if (reverseFlag) {
                Collections.reverse(levelValues);
            }
            resultList.add(levelValues);
            reverseFlag = !reverseFlag;
        }

        return resultList;
    }
}
```

### 复杂度

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n)，每个节点入队出队各一次，反转单层合计也是 O(n) |
| 空间 | O(n)，队列最坏存一层节点，加上结果列表 |

---

## 关键点

1. **骨架就是 #102 的层序遍历**——BFS 部分一字不差，只是多了一个 `reverseFlag` 标记，理解成本很低。

2. **入队顺序始终左→右、不能动**——反转只针对「已经收集好的 `levelValues`」，队列本身永远按左、右子树顺序入队。如果为了省反转而在入队时倒着放，反而会破坏下一层的顺序。

3. **反转用 `Collections.reverse`，不是 `List.reversed()`**——`List.reversed()` 是 Java 21 才引入的方法，在 Java 17 及更早版本编译不过；而且它返回的是视图（view），不修改原列表。`Collections.reverse` 原地反转，Java 8 起一直可用，语义也最直白。

4. **`reverseFlag` 每次循环末尾翻转**——从根层（第 0 层，不反转）开始，第 1、3、5… 层反转，正好符合「从左到右、从右到左交替」的定义。

5. **空树靠前置 `root == null` 兜底**——否则下面 `queue.addLast(root)` 会空指针。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#102](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 层序遍历 | 正序版，去掉 `reverseFlag` 即可 |
| [#107](https://leetcode.cn/problems/binary-tree-level-order-traversal-ii/) | 二叉树的层序遍历 II | 自底向上，最后整体逆序即可 |
| [#199](https://leetcode.cn/problems/binary-tree-right-side-view/) | 二叉树的右视图 | 同为层序遍历，只取每层最后一个节点 |
