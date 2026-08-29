# LeetCode 98 - Validate Binary Search Tree（验证二叉搜索树）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | https://leetcode.cn/problems/validate-binary-search-tree/ |
| 类别 | 树 · DFS / 中序遍历 |
| 关联题目 | #94 二叉树的中序遍历 · #530 二叉搜索树的最小绝对差 · #230 二叉搜索树中第 K 小的元素 · #700 二叉搜索树中的搜索 |

---

## 题目描述

给你一个二叉树的根节点 `root`，判断其是否是一个**有效的二叉搜索树**。

有效二叉搜索树定义如下：

- 节点的**左子树**只包含**小于**当前节点的数
- 节点的**右子树**只包含**大于**当前节点的数
- 所有左子树和右子树**自身必须也是**二叉搜索树

### 示例

```
示例 1：
输入：root = [2,1,3]
输出：true

示例 2：
输入：root = [5,1,4,null,null,3,6]
输出：false
解释：根节点的值是 5，但右子节点的值是 4（4 < 5），违反「右子树必须全部大于根」
```

### 约束

- 树中节点数目范围在 `[1, 10^4]` 内
- `-2^31 <= Node.val <= 2^31 - 1`

---

## 解题思路

### 核心性质：BST 的中序遍历是「严格递增序列」

二叉搜索树最本质的性质是：**对 BST 做中序遍历（左 → 根 → 右），得到的序列严格递增**。

反过来也成立：如果一棵二叉树的中序序列严格递增，那它就是 BST。

这就把「判断 BST」转化成了「中序遍历 + 检查是否严格递增」，两步即可完成。

### ❌ 常见错误：只比较「父子节点」

很多人会写成这样：

```java
// 错误写法！
return (root.left == null || root.left.val < root.val)
    && (root.right == null || root.right.val > root.val)
    && isValidBST(root.left) && isValidBST(root.right);
```

它只检查了**局部**的父子关系，忽略了**祖先节点**对整棵子树的约束。反例：

```
        10
       /  \
      5    15
          /  \
         6    20
```

- 局部检查全部通过：`5 < 10` ✓，`15 > 10` ✓，`6 < 15` ✓，`20 > 15` ✓ → 误判为 `true`
- 但 **6 在根节点 10 的右子树中**，却 `6 < 10`，违反「右子树所有节点必须大于根」→ 正确答案是 `false`

**根因**：右子树中的每个节点不仅要大于它的直接父节点，还要大于**所有祖先中作为「下界」的那个值**。节点 6 的下界应该是 10，而不是 15。

用中序序列则天然规避了这个问题——这棵树的中序序列是 `[5,10,6,15,20]`，扫描到 `10 > 6` 立刻判非法。**祖先约束被「全局有序」这件事一次性覆盖了**，不需要显式传递上下界。

---

## 代码实现

### 思路

1. **中序递归收集**：`traversal` 按「左 → 根 → 右」访问，把节点值依次加入 `resultList`。若是 BST，这个列表天然升序
2. **扫一遍判严格递增**：从 `index = 1` 开始，只要出现「后一个 ≤ 前一个」，立即返回 `false`
3. 全程无逆序 → 返回 `true`

### 代码

```java
class Solution {
    private List<Integer> resultList = new ArrayList<>();

    public boolean isValidBST(TreeNode root) {
        traversal(root);

        // 中序序列必须严格递增：后一个必须 > 前一个
        for (int index = 1; index < resultList.size(); index++) {
            if (resultList.get(index) <= resultList.get(index - 1)) {
                return false;
            }
        }
        return true;
    }

    private void traversal(TreeNode node) {
        if (node == null) {
            return;
        }
        traversal(node.left);
        resultList.add(node.val);
        traversal(node.right);
    }
}
```

### 复杂度

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 中序遍历 O(n) + 扫描列表 O(n)，每个节点最多访问一次 |
| 空间 | O(n) — `resultList` 存全部节点值；递归栈 O(h)，平衡树 O(log n)，最坏退化为链表时 O(n) |

---

## 关键点

1. **BST 中序序列严格递增**——这是本题的题眼，整个解法都建立在这个性质上。它把「子树范围约束」这个二维问题压缩成了一维的「相邻元素比较」

2. **不能只比较父子节点**：必须覆盖祖先传下来的约束。反例 `[10,5,15,null,null,6,20]` 用局部判断会误判为 `true`

3. **严格递增要用 `<=` 判 false**：BST 定义中左子树「小于」、右子树「大于」，不含等于，出现重复值即非法。写成 `<` 判断（即只在 `resultList.get(index) < resultList.get(index - 1)` 时返回 false）会放过重复值

4. **必须遍历完整棵树才能判定**：先中序收集完，才有得比较，所以不存在「发现非法立即停止」的剪枝——即使根节点的左右子树已经明显违法，也要走完全量遍历。这是「先存后判」这种写法的固有代价

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#94](https://leetcode.cn/problems/binary-tree-inorder-traversal/) | 二叉树的中序遍历 | 本题的遍历框架本身，递归 / 迭代两种写法都应掌握 |
| [#530](https://leetcode.cn/problems/minimum-absolute-difference-in-bst/) | 二叉搜索树的最小绝对差 | 同样利用「中序递增」，比较相邻节点差值取最小 |
| [#230](https://leetcode.cn/problems/kth-smallest-element-in-a-bst/) | 二叉搜索树中第 K 小的元素 | 取中序序列的第 K 个，可提前计数终止 |
| [#700](https://leetcode.cn/problems/search-in-a-binary-search-tree/) | 二叉搜索树中的搜索 | 利用 BST 有序性做二分查找式下降，O(h) |
| [#99](https://leetcode.cn/problems/recover-binary-search-tree/) | 恢复二叉搜索树 | 中序序列中有两个节点被交换，找逆序对 |
