# LeetCode 637 - Average of Levels in Binary Tree（二叉树的层平均值）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉树的层平均值](https://leetcode.cn/problems/average-of-levels-in-binary-tree/) |
| 类别 | 二叉树 / BFS（层序遍历） |
| 关联题目 | #102 层序遍历 · #103 锯齿形层序遍历 · #199 二叉树的右视图 |

---

## 题目描述

给定一个非空二叉树的根节点 `root`，以数组的形式返回**每一层节点值的平均值**。

示例：

```
示例 1：
输入：root = [3,9,20,null,null,15,7]
输出：[3.00000, 14.50000, 11.00000]
解释：第 0 层 = 3，第 1 层 = (9 + 20) / 2 = 14.5，第 2 层 = (15 + 7) / 2 = 11

示例 2：
输入：root = [3,9,20,15,7]
输出：[3.00000, 14.50000, 11.00000]
```

约束：

- 树中节点数在 `[1, 10^4]` 范围内
- `-2^31 <= Node.val <= 2^31 - 1`

## 解题思路

这是标准的 **BFS 层序遍历**模板题，和 #102 层序遍历几乎一样，区别只是每层求的是「平均值」而不是「收集节点列表」。

层序遍历用队列（`Deque`）实现，关键技巧在于**如何区分每一层**：

1. 每次进入 `while` 循环时，队列里装的正好是**当前这一层的所有节点**，所以 `levelSize = deque.size()` 就是本层节点数；
2. 用内层 `for` 循环恰好处理 `levelSize` 个节点，边弹出边累加 `levelSum`，同时把它们的左右子节点入队（供下一层用）；
3. 内层循环结束，本层处理完毕，用 `levelSum / levelSize` 算出平均值，加入结果列表。

两个容易忽略的细节：累加和用 `long` 而不是 `int`（节点值可达 `int` 边界，一层多个大值相加会溢出）；除法前把 `levelSize` 乘 `1.0` 转成 `double`，避免整数除法丢掉小数部分。

## 代码实现

```java
import java.util.*;

public class Leetcode_637 {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> resultList = new ArrayList<>();
        if (root == null) {
            return resultList;
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.add(root);
        while (!deque.isEmpty()) {
            int levelSize = deque.size();
            long levelSum = 0;
            for (int index = 0; index < levelSize; index++) {
                TreeNode node = deque.pollFirst();
                levelSum += node.val;

                if (node.left != null) {
                    deque.addLast(node.left);
                }

                if (node.right != null) {
                    deque.addLast(node.right);
                }
            }

            resultList.add(levelSum / (levelSize * 1.0));
        }

        return resultList;
    }
}
```

复杂度：时间 O(n)（每个节点进出队列一次）；空间 O(n)（队列最坏存一整层节点）。

## 关键点

1. **`levelSize = deque.size()` 是层序遍历的核心**：进入内层循环前记录队列长度，这个长度就是当前层的节点数，内层 `for` 严格只处理这么多，就能把「按层」划分清楚。
2. **`levelSum` 用 `long` 防溢出**：`Node.val` 范围是 `-2^31 ~ 2^31-1`，一层若有多个接近 `2^31-1` 的节点，用 `int` 累加会溢出，必须用 `long`。
3. **`levelSize * 1.0` 转浮点再除**：整数 `levelSum / levelSize` 会做整数除法丢掉小数（如 `29 / 2 = 14`），乘 `1.0` 后转成 `double` 除法才能得到 `14.5`。
4. **队列 `addLast` / `pollFirst` 配合**：新节点从队尾进、处理从队头出，保证 FIFO，按层从左到右遍历。
