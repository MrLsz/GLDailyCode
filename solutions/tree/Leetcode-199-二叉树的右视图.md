# LeetCode 199 - Binary Tree Right Side View（二叉树的右视图）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [二叉树的右视图](https://leetcode.cn/problems/binary-tree-right-side-view/) |
| 类别 | 二叉树 · BFS（广度优先搜索） |
| 关联题目 | #102 层序遍历、#104 最大深度、#559 N叉树的最大深度 |

---

## 题目描述

给定一个二叉树的根节点 `root`，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。

### 示例

```
输入：root = [1,2,3,null,5,null,4]
输出：[1,3,4]
解释：
    1
   / \
  2   3
   \   \
    5   4
```

```
输入：root = [1,2,3,4,null,null,null,5]
输出：[1,3,4,5]
```

```
输入：root = [1,null,3]
输出：[1,3]
```

```
输入：root = []
输出：[]
```

### 约束

- 二叉树的节点个数的范围是 `[0, 100]`
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：层序遍历，每层只取最后一个出队的节点

「从右侧看」看到的，其实就是**每一层最靠右的那个节点**。站在右边，左子树里被挡住的节点看不见，只有每一层最右边的节点会进入视野。

层序遍历（BFS）天然是**按层、从左到右**依次访问节点的：每轮 while 处理一层，for 循环里从左到右把该层节点逐个出队。所以每一层**最后一个出队**的节点，就是这一层最右边的节点，把它收集起来就是右视图。

相比先把整棵树的层序遍历结果存下来、再回头取每层最后一个，可以直接在层序遍历的过程中判断「是否本层最后一个」，是就立刻加入结果，省掉中间存储。

以 `root = [1,2,3,null,5,null,4]` 为例：

- 第 0 层 `[1]`：最后一个出队是 `1`，收集；
- 第 1 层 `[2,3]`：从左到右出队，最后一个是 `3`，收集；
- 第 2 层 `[5,4]`：最后一个是 `4`，收集。

最终 `[1,3,4]`，正好是右视图。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 每个节点访问一次 |
| 空间 | O(n) — 队列最多存储最宽层的节点数；结果列表 O(树高) |

---

## 代码实现

### 思路

1. 空树直接返回空列表；
2. 根节点入队，进入层序遍历主循环；
3. 每轮开始时用 `levelSize = queue.size()` 固定本层节点数（因为 for 循环内会往队列加入下一层节点，必须用初始值控制本层范围）；
4. for 循环从左到右出队本层节点，当 `index == levelSize - 1`（本层最后一个）时，把该节点值加入结果；
5. 出队时把非空的左右子节点依次入队，保证下一层仍是从左到右的顺序。

### 代码

```java
public List<Integer> rightSideView(TreeNode root) {
    List<Integer> resultList = new ArrayList<>();
    if (root == null) {
        return resultList;
    }

    // 层序遍历：每层最后一个出队的节点，就是从右边看到的节点
    Deque<TreeNode> queue = new ArrayDeque<>();
    queue.addLast(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        for (int index = 0; index < levelSize; index++) {
            TreeNode node = queue.pollFirst();

            // 本层最后一个出队，即为右视图该层的值
            if (index == levelSize - 1) {
                resultList.add(node.val);
            }

            if (node.left != null) {
                queue.addLast(node.left);
            }
            if (node.right != null) {
                queue.addLast(node.right);
            }
        }
    }

    return resultList;
}
```

### 复杂度

- **时间 O(n)**：每个节点恰好入队、出队一次。
- **空间 O(n)**：队列最多存一层节点；结果列表最多存树高个元素。

---

## 关键点

1. **为什么「每层最后出队」就是右视图**：层序遍历按层从左到右出队，一层的最后一个节点必然是这一层最靠右的节点，这正是站在右侧能看到的那一个。

2. **`levelSize` 必须在每轮开始前固定**：for 循环体内会把下一层节点 `addLast` 进队列，若直接拿 `queue.size()` 作为循环上界，会越界把下一层也算进本层。所以每轮开头先 `levelSize = queue.size()` 锁定本层范围，这是层序遍历的标准技巧。

3. **左子节点先入队、右子节点后入队**：入队顺序决定了下层的出队顺序。先左后右才能保证每层从左到右，最后一个出队的才会是最右节点；顺序反了右视图会变成左视图。

4. **空树返回空列表**：`root == null` 时没有层可言，直接返回 `new ArrayList<>()`，不能返回 `null`（题目要求返回列表）。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#102](https://leetcode.cn/problems/binary-tree-level-order-traversal/) | 层序遍历 | 基础 BFS 模板，输出每层全部节点；本题只取每层最后一个 |
| [#104](https://leetcode.cn/problems/maximum-depth-of-binary-tree/) | 二叉树的最大深度 | 同为树的遍历，但关注「层数」而非「每层最右值」 |
| [#559](https://leetcode.cn/problems/maximum-depth-of-n-ary-tree/) | N 叉树的最大深度 | 同为 BFS 层序思想，但子节点从二叉扩展为 N 叉 |
