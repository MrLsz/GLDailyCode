# Leetcode-450-删除二叉搜索树中的节点

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [删除二叉搜索树中的节点](https://leetcode.cn/problems/delete-node-in-a-bst/) |
| 类别 | Tree |
| 关联题目 | #700 二叉搜索树中的搜索、#701 二叉搜索树中的插入、#98 验证二叉搜索树 |

---

## 题目描述

给定一个二叉搜索树的根节点 `root` 和一个值 `key`，删除二叉搜索树中的 `key` 对应的节点，并保证二叉搜索树的性质不变。返回二叉搜索树（有可能被更新）的根节点的引用。

示例：

```
输入：root = [5,3,6,2,4,null,7], key = 3
输出：[5,4,6,2,null,null,7]
```

```
输入：root = [5,3,6,2,4,null,7], key = 0
输出：[5,3,6,2,4,null,7]
解释：二叉树不包含值为 0 的节点
```

```
输入：root = [], key = 0
输出：[]
```

约束：

- 节点数范围 `[0, 10^4]`
- `-10^5 <= Node.val <= 10^5`
- 节点值唯一
- `root` 是合法的二叉搜索树

## 解题思路

删除 BST 节点是所有 BST 操作里最绕的，难点不在「找到」，而在「删掉之后怎么把树重新接起来、保持 BST 性质」。整个逻辑可以按被删节点的孩子情况分成四类，从简单到复杂逐个处理。

先递归定位：`node.val > key` 就去左子树删、`node.val < key` 就去右子树删，并把返回值接回当前节点的对应指针——这就是 BST 递归删除的标准骨架。找到目标节点后，分四种情况：

1. **左右都空（叶子）**：直接返回 `null`，父节点接到空指针即可。
2. **只有右孩子**：返回 `node.right`，让父节点直接指向右孩子，被删节点自然断开。
3. **只有左孩子**：返回 `node.left`，对称处理。
4. **左右都有孩子**：这是唯一麻烦的情况。策略是「找右子树的最小节点」来承接：在右子树里一路往左走到头，找到最小节点 `targetNode`（它没有左孩子），然后把被删节点的整棵左子树挂到 `targetNode.left`，最后返回 `node.right` 作为新根。

为什么第 4 种这样接是对的？BST 性质要求：左子树所有值 < 右子树所有值。右子树最小节点 `targetNode` 是右子树里值最小的，它没有左孩子，正好有「空位」可以挂被删节点的左子树；而左子树里所有值都小于原节点、也就小于右子树里任何值，挂到 `targetNode.left` 后依然满足「小于 targetNode」。返回 `node.right` 作为新根后，整棵左子树通过 `targetNode` 重新并回了树里，BST 性质完整保留。

以示例 1 删除 `3` 为例：节点 3 左右都有孩子，右子树 `[4,null,7]` 的最小节点是 4（没有左孩子），把 3 的左子树 `2` 挂到 `4.left`，返回右子树根 4，最终 5.left=4、4.left=2，删除完成。

复杂度：时间 O(h)（定位走树高，最坏 O(n)）；空间 O(h)（递归栈）。

## 代码实现

```java
package gldailycode.tree;

import gldailycode.common.TreeNode;

public class Leetcode_450 {
    public TreeNode deleteNode(TreeNode root, int key) {
        return recursion(root, key);
    }

    public TreeNode recursion(TreeNode node, int key) {
        if (node == null) {
            return null;
        }

        if (node.val > key) {
            node.left = recursion(node.left, key);
        } else if (node.val  < key) {
            node.right = recursion(node.right, key);
        } else {
            if (node.left == null && node.right == null) {
                return null;
            }

            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            // 如果左右孩子都有值，在目标节点右侧进行寻找，找到最小的节点N，然后将目标节点的左侧孩子节点放在N的左侧
            TreeNode targetNode = node.right;
            while (targetNode.left != null) {
                targetNode = targetNode.left;
            }

            targetNode.left = node.left;
            return node.right;
        }

        return node;
    }
}
```

## 关键点

1. **四类情况缺一不可，且判断顺序有讲究**：先判叶子（双空）、再判单空（只有右 / 只有左）、最后处理双非空。顺序乱的话，双空会被「只有左」或「只有右」误接。
2. **双孩子情况的核心是「右子树最小节点」**：它没有左孩子，是右子树里唯一有「左空位」能承接被删节点左子树的位置，挂上去后 BST 性质依然成立。
3. **递归返回值接回父节点指针**：`node.left = recursion(...)`、`node.right = recursion(...)` 这两行是删除生效的关键——子树的形态可能被删改，必须把新根接回来。
4. **删除不存在的 key 返回原树**：递归一路找到空节点返回 `null`，但沿途指针都接回了原值，最终整棵树不变，对应示例 2。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #700 | 二叉搜索树中的搜索 | 只有「找」，没有「删」，是本题的定位部分 |
| #701 | 二叉搜索树中的插入 | 与删除对称的操作，同样利用 BST 性质递归定位 |
| #98 | 验证二叉搜索树 | 理解 BST 性质（左小右大）的基础，本题所有操作都建立在该性质上 |
