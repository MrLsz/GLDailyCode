# LeetCode 257 - Binary Tree Paths（二叉树的所有路径）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [二叉树的所有路径](https://leetcode.cn/problems/binary-tree-paths/) |
| 类别 | 二叉树 · DFS · 回溯 |
| 关联题目 | #113 路径总和 II、#112 路径总和、#199 二叉树的右视图 |

---

## 题目描述

给你一个二叉树的根节点 `root`，按任意顺序，返回所有从根节点到叶子节点的路径。

叶子节点是指没有子节点的节点。

### 示例

```
输入：root = [1,2,3,null,5]
输出：["1->2->5","1->3"]
解释：
    1
   / \
  2   3
   \
    5
```

```
输入：root = [1]
输出：["1"]
```

### 约束

- 树中节点的数目在范围 `[1, 100]` 内
- `-100 <= Node.val <= 100`

---

## 解题思路

### 核心思想：DFS 深度优先遍历 + 回溯，到叶子节点时把路径拼成字符串

要找出所有「根到叶子」的路径，本质是遍历树的每一条从根出发、到叶子结束的路径。用深度优先搜索（DFS）往下走，同时用一个列表 `pathList` 记录当前路径上的节点值；一旦走到叶子节点，就把 `pathList` 里的值拼成 `"1->2->5"` 这样的字符串，加入结果。

关键在于**回溯**：`pathList` 是全程共享的，走完左子树回到分叉点时，必须把左子树的节点从 `pathList` 里移除，否则再去走右子树时，左子树的节点会「残留」在路径里，拼出错误结果。所以代码结构是：

1. 当前节点入路径 `pathList.add(node.val)`；
2. 若是叶子，拼字符串并收集；
3. 否则递归左右子树；
4. 最后 `pathList.remove(pathList.size() - 1)` 把当前节点移出，回到父节点。

以 `root = [1,2,3,null,5]` 为例：

- 从 `1` 出发，`pathList = [1]`；
- 走左子树 `2`，`pathList = [1,2]`；`2` 不是叶子，继续走 `5`，`pathList = [1,2,5]`；`5` 是叶子，拼出 `"1->2->5"`，然后回溯 `5` 出路径、`2` 出路径；
- 回到 `1`，走右子树 `3`，`pathList = [1,3]`；`3` 是叶子，拼出 `"1->3"`；
- 最终 `["1->2->5","1->3"]`。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n²) — 每个节点访问一次 O(n)；每个叶子拼一条路径，最坏路径长 O(n)、叶子 O(n)，故上界 O(n²) |
| 空间 | O(n) — 递归栈深度 O(树高) ≤ O(n)，`pathList` O(树高)；结果列表本身不算额外空间 |

---

## 代码实现

### 思路

1. 主方法初始化结果列表 `resultList`，调用递归辅助方法；
2. `recursion` 遇到 `null` 直接返回（终止条件）；
3. 当前节点入路径；
4. 若是叶子（左右都为空），把 `pathList` 拼成 `"a->b->c"` 形式加入结果；
5. 否则递归非空的左右子树；
6. 当前节点出路径（回溯），保证回到父节点时路径是干净的。

### 代码

```java
public List<String> binaryTreePaths(TreeNode root) {
    List<String> resultList = new ArrayList<>();
    recursion(root, new ArrayList<>(), resultList);
    return resultList;
}

// 回溯：pathList 记录「根到当前节点」的路径，走到叶子时拼成字符串
private void recursion(TreeNode node, List<Integer> pathList, List<String> resultList) {
    if (node == null) {
        return;
    }

    // 当前节点入路径
    pathList.add(node.val);

    // 叶子节点：把整条路径拼成 "1->2->3" 形式
    if (node.left == null && node.right == null) {
        StringBuilder path = new StringBuilder();
        for (int i = 0; i < pathList.size(); i++) {
            if (i > 0) {
                path.append("->");
            }
            path.append(pathList.get(i));
        }
        resultList.add(path.toString());
    } else {
        // 非叶子：递归左右子树
        if (node.left != null) {
            recursion(node.left, pathList, resultList);
        }
        if (node.right != null) {
            recursion(node.right, pathList, resultList);
        }
    }

    // 回溯：当前节点出路径，回到父节点继续走别的分支
    pathList.remove(pathList.size() - 1);
}
```

### 复杂度

- **时间 O(n²)**：每个节点访问一次；每个叶子节点都要把当前 `pathList` 完整拼成字符串，拼接代价等于路径长度（最坏 O(n)），叶子最多 O(n) 个，故最坏上界 O(n²)。
- **空间 O(n)**：递归栈深度 O(树高)，`pathList` 存 O(树高) 个节点值；`resultList` 是输出本身。

---

## 关键点

1. **为什么必须回溯**：`pathList` 是整棵树共享的一份路径记录。走完一条路径返回分叉点时，若不 `remove`，前一条路径的节点会污染下一条路径。所以「入路径 `add`」和「出路径 `remove`」必须成对出现，这正是回溯的精髓。

2. **叶子节点的判定**：`node.left == null && node.right == null` 才是叶子（两个子节点都没有）。只判断 `node == null` 会在「只有一个子节点」时把非叶子误当成终点。

3. **`remove` 放在方法末尾统一执行**：当前节点入路径后，无论它是叶子还是内部节点，处理完都要出路径。放在末尾一处 `remove`，比分散在每个分支里更对称、更不容易漏，保证每次递归调用结束时 `pathList` 恢复到进入前的状态。

4. **`null` 节点直接 `return`**：作为递归终止条件，处理「父节点只有一个子节点」时另一侧为 `null` 的情况，避免空指针。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#113](https://leetcode.cn/problems/path-sum-ii/) | 路径总和 II | 同为收集所有「根到叶子」路径，但多了一层「路径和等于 target」的过滤 |
| [#112](https://leetcode.cn/problems/path-sum/) | 路径总和 | 只判断是否存在满足和的路径，不输出具体路径 |
| [#199](https://leetcode.cn/problems/binary-tree-right-side-view/) | 二叉树的右视图 | 同为树遍历，但用层序遍历取每层最右，而非 DFS 回溯找路径 |
