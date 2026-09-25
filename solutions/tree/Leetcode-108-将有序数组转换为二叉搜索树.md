# Leetcode-108-将有序数组转换为二叉搜索树

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [将有序数组转换为二叉搜索树](https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/) |
| 类别 | Tree |
| 关联题目 | #109 有序链表转换二叉搜索树、#98 验证二叉搜索树、#105 从前序与中序遍历序列构造二叉树 |

---

## 题目描述

给你一个整数数组 `nums`，其中元素已经按 **升序** 排列，请你将其转换为一棵 **高度平衡** 的二叉搜索树。

高度平衡二叉树是一棵满足「每个节点的左右两个子树的高度差的绝对值不超过 1」的二叉树。

示例：

```
输入: nums = [-10,-3,0,5,9]
输出: [0,-3,9,-10,null,5]
解释: [0,-10,5,null,-3,null,9] 也是正确答案。
```

```
输入: nums = [1,3]
输出: [3,1]
解释: [1,3] 和 [3,1] 都是高度平衡二叉搜索树。
```

约束：

- `1 <= nums.length <= 10^4`
- `-10^4 <= nums[i] <= 10^4`
- `nums` 按严格递增顺序排列

## 解题思路

题目的核心约束有两个：结果必须是 **二叉搜索树**，同时要 **高度平衡**。而数组本身是升序的，所以思路可以一步到位——**二分取中间元素作为当前子树的根，左右两段分别递归构建左右子树**。

为什么取中间元素就能同时满足两个条件：

1. **保证二叉搜索树**：因为数组升序，取 `midIndex` 作根后，左半段 `[left, midIndex-1]` 全部小于它，右半段 `[midIndex+1, right]` 全部大于它，递归下去每一层都满足「左 < 根 < 右」，天然构成 BST。
2. **保证高度平衡**：每次都从正中间切开，左右两段的元素个数最多相差 1，因此递归构建出来的左右子树高度差也最多是 1，正好满足平衡定义。

递归函数 `recursion(nums, leftIndex, rightIndex)` 表示「把 `nums` 的闭区间 `[leftIndex, rightIndex]` 转换成平衡 BST 的根节点」：

1. 若 `leftIndex > rightIndex`，说明区间为空，返回 `null`（叶子节点的空子树）；
2. 计算中点 `midIndex = leftIndex + (rightIndex - leftIndex) / 2`；
3. 用 `nums[midIndex]` 建根节点；
4. 左子树 = `recursion(nums, leftIndex, midIndex - 1)`；
5. 右子树 = `recursion(nums, midIndex + 1, rightIndex)`；
6. 返回根节点。

中点公式写成 `leftIndex + (rightIndex - leftIndex) / 2` 而不是 `(leftIndex + rightIndex) / 2`，是为了避免 `leftIndex + rightIndex` 直接相加时整型溢出，虽然本题 `nums.length <= 10^4` 远不会溢出，但这是二分里通用的安全写法。

外层方法 `sortedArrayToBST` 先做空数组特判，再用整个数组的闭区间 `[0, nums.length - 1]` 启动递归。

## 代码实现

```java
public class Leetcode_108 {
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }

        return recursion(nums, 0, nums.length - 1);
    }

    private TreeNode recursion(int[] nums, int leftIndex, int rightIndex) {
        if (leftIndex > rightIndex) {
            return null;
        }

        int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
        TreeNode treeNode = new TreeNode(nums[midIndex]);
        treeNode.left = recursion(nums, leftIndex, midIndex - 1);
        treeNode.right = recursion(nums, midIndex + 1, rightIndex);
        return treeNode;
    }
}
```

复杂度：时间 O(n)（每个元素恰好被访问一次）；空间 O(log n)（递归栈深度等于平衡树的高度，约为 log n）。

## 关键点

1. **取中间元素作根是「一举两得」**：数组升序让「取中点」同时满足 BST 的有序性和平衡性，不需要额外的旋转或调整，这是本题比一般「构造平衡 BST」简单的原因。
2. **递归区间用「闭区间」**：base case 是 `leftIndex > rightIndex` 返回 `null`。递归时左右子区间分别传 `[leftIndex, midIndex-1]` 和 `[midIndex+1, rightIndex]`，中点本身已被当前根占用，必须从两端区间里排除掉，否则会重复建节点甚至死循环。
3. **中点公式防溢出**：`leftIndex + (rightIndex - leftIndex) / 2` 是二分的标准写法，避免 `(leftIndex + rightIndex)` 相加溢出。
4. **空数组要特判**：`nums.length == 0` 时直接返回 `null`，否则 `recursion(nums, 0, -1)` 虽然也能靠 base case 返回 `null`，但显式判断更清晰。

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| #109 | 有序链表转换二叉搜索树 | 数据源从数组换成链表，不能 O(1) 随机取中点，需要用快慢指针找中点 |
| #98 | 验证二叉搜索树 | 反向操作：给定一棵树，验证它是否是合法的 BST，用中序遍历 + 前驱值比较 |
| #105 | 从前序与中序遍历序列构造二叉树 | 同样是「构造 BST」，但给的是前序 + 中序两个序列，靠前序首元素定位根 |
