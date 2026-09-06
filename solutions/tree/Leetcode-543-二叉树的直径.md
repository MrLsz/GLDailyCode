# LeetCode 543 - Diameter of Binary Tree（二叉树的直径）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | https://leetcode.cn/problems/diameter-of-binary-tree/ |
| 类别 | 二叉树 · 后序递归 |
| 关联题目 | #104 二叉树的最大深度 · #110 平衡二叉树 · #124 二叉树中的最大路径和 |

---

## 题目描述

给定一棵二叉树的根节点 `root`，返回该树的 **直径**。

二叉树的 **直径** 是指树中任意两个节点之间**最长路径**的 **边数**。这条路径可能经过也可能不经过根节点 `root`。

两节点之间路径的长度由它们之间边数表示。

### 示例

```
输入：root = [1,2,3,4,5]
输出：3
解释：最长路径 [4,2,1,3] 或 [5,2,1,3]，长度为 3（边数）

输入：root = [1,2]
输出：1
```

### 约束

- 树中的节点数在范围 `[1, 10^4]` 内
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：后序递归，在算高度的「顺手」维护全局最大值

直径不一定过根（如 `[4,2,1,3]` 弯在节点 1 处），所以要考察**每一个节点**。对任意节点 `node`，**经过它的最长路径**的边数是：

```
左子树深度 + 右子树深度
```

（路径从左子树最深处上来、穿过 `node`、下到右子树最深处。）

于是递归函数仍然只干一件事——**返回子树高度**（`max(left, right) + 1`，与 #104 完全一样），但在每个节点算完左右高度的那一刻，**顺手**用 `leftDepth + rightDepth` 去刷新一个成员变量 `maxValue`。遍历结束，`maxValue` 就是直径。

> **一个递归函数、两个产出**：返回值是「给父节点用的高度」，成员变量是「给自己用的全局答案」。这是树形 DP 里「自下而上收集信息」的经典模式。

---

## 代码实现

### 代码

```java
private int maxValue = Integer.MIN_VALUE;

public int diameterOfBinaryTree(TreeNode root) {
    traversal(root);
    return maxValue;
}

public int traversal(TreeNode node) {
    if (node == null) {
        return 0;                                   // 空节点高度 0
    }

    int leftDepth = traversal(node.left);           // 后序：先算左右子树高度
    int rightDepth = traversal(node.right);

    maxValue = Math.max(maxValue, leftDepth + rightDepth);  // 经过 node 的最长路径（边数）
    return Math.max(leftDepth, rightDepth) + 1;     // 返回给父节点：node 的高度
}
```

### 复杂度

- **时间 O(n)**：每个节点访问一次
- **空间 O(h)**：递归栈深为树高 h，最坏（链状树）O(n)

> **一处精简说明**：原 `traversal` 是 `public`，但它只被类内部递归调用，收敛为 `private` 更符合封装习惯。逻辑零改动。

---

## 关键点

1. **「经过 node 的路径长」与「node 的高度」是两回事，但来自同一次计算**
   - 给父节点用的：`Math.max(left, right) + 1`——只能选一侧往上走；
   - 给全局答案用的：`leftDepth + rightDepth`——路径可以**同时**伸进左右两侧。
   这就是为什么返回值只带一个 `max`，而刷新答案时用的是**相加**。混淆这两个量是本题最典型的错误（写成 `max(left, right) + 1` 去刷新 maxValue，会漏掉不经过根的弯路径）。

2. **直径按「边数」计，深度按「节点数」计，两者天然对齐**
   高度递推 `max(left, right) + 1` 算出的是**节点数口径**的深度，而 `left + right` 恰好等于**边数口径**的路径长——路径「左最深→node→右最深」经过 `left + right + 1` 个节点，即 `left + right` 条边。**两个口径不用换算，公式自己就对了**，但要知道为什么，否则改成按节点数计直径（#543 的变形问法）时会差 1。

3. **为什么必须用成员变量而不能只用返回值**
   返回值只有一个通道，已经被「高度」占用了；直径是「每个节点局部答案」的最大值，需要一个独立的槽位来汇总。三种常见替代：成员变量（本题）、`int[]` 参数带出、新建一个 Result 类同时返回两个值。成员变量最简洁，但注意**多次调用入口方法时要重置**（本题 LeetCode 每个用例新建实例，不受影响）。

4. **与 #110 平衡二叉树是同一个模式的两个变体**
   两者都是「后序返回高度 + 成员变量/哨兵携带额外信息」：
   - #110：额外信息是「是否失衡」，用**返回值 -1 哨兵**携带，可以提前终止；
   - #543：额外信息是「全局最大路径」，用**成员变量**携带，必须遍历完整棵树。
   对比记忆：**需要剪枝的用返回值哨兵，需要全局汇总的用成员变量**。

5. **`Integer.MIN_VALUE` 起点是保险写法，`0` 也正确**
   约束 `n >= 1`，至少一个节点，首次刷新时 `leftDepth + rightDepth >= 0`，所以初值 `0` 同样安全。`MIN_VALUE` 的好处是语义明确「求最大，未初始化」——在约束不明的场景下更稳。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#104](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 二叉树的最大深度 | 本题的「底盘」：纯后序求高度，只保留 `return` 不维护全局变量 |
| [#110](https://leetcode.cn/problems/balanced-binary-tree/) | 平衡二叉树 | 同款「返回高度 + 携带额外信息」，但用 -1 哨兵走返回值通道（可剪枝） |
| [#124](https://leetcode.cn/problems/binary-tree-maximum-path-sum/) | 二叉树中的最大路径和 | **Hard 加强版**：路径换成「节点和」最大，且节点值可为负——负贡献一侧要舍去（取 max(0, x)） |
| [#687](https://leetcode.cn/problems/longest-univalue-path/) | 最长同值路径 | 同框架：刷新全局答案时多一个「父子同值」的判断条件 |
