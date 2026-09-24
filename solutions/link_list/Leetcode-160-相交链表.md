# LeetCode 160 - Intersection of Two Linked Lists（相交链表）

| 项目 | 内容 |
|------|------|
| 难度 | Easy |
| 链接 | [相交链表](https://leetcode.cn/problems/intersection-of-two-linked-lists/) |
| 类别 | 链表 |
| 关联题目 | #141 环形链表、#142 环形链表 II、#21 合并两个有序链表 |

---

## 题目描述

给你两个单链表的头节点 `headA` 和 `headB`，请你找出并返回两个单链表相交的起始节点。如果两个链表不存在相交节点，返回 `null`。

题目数据保证整个链式结构中不存在环。注意，函数返回结果后，链表必须保持其原始结构。

### 示例

```
输入：intersectVal = 8, listA = [4,1,8,4,5], listB = [5,6,1,8,4,5], skipA = 2, skipB = 3
输出：Intersected at '8'
解释：相交节点的值为 8（注意，如果两个链表相交则不能为 0）。
```

```
输入：intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
输出：Intersected at '2'
```

```
输入：intersectVal = 0, listA = [2,6,4], listB = [1,5], skipA = 3, skipB = 2
输出：null
解释：从各自的表头开始算起，链表 A 为 [2,6,4]，链表 B 为 [1,5]，没有交点。
```

### 约束

- `listA` 中节点数目为 `m`，`listB` 中节点数目为 `n`
- `1 <= m, n <= 3 * 10^4`
- `1 <= Node.val <= 10^5`
- `0 <= skipA <= m`，`0 <= skipB <= n`
- 如果 `listA` 和 `listB` 没有交点，`intersectVal` 为 `0`；如果有交点，`intersectVal == listA[skipA] == listB[skipB]`

---

## 解题思路

### 核心思想：先算长度差、对齐起点，再同步走找交点

两条链表一旦相交，**从交点到末尾的整段都是共享的**——因为每个节点只有一个 `next`，不可能在相交之后又分叉。这意味着：从交点开始，两条链表剩下的长度完全相同。

所以只要让两条链表**从「剩余长度相同」的位置开始同步前进**，第一个相同的节点就一定是交点。做法分三步：

1. 分别统计 `headA`、`headB` 的长度；
2. 让较长的链表先走 `|headALength - headBLength|` 步，把两条链表的「剩余长度」对齐；
3. 两条链表同步向后走，第一个相同的节点就是交点；走到末尾都没遇到相同的就返回 `null`。

以示例 1 为例，`listA = [4,1,8,4,5]`（长 5）、`listB = [5,6,1,8,4,5]`（长 6），长度差 1：

- `headB` 先走 1 步，从节点 `6` 开始；`headA` 从节点 `4` 开始；
- 此时两边剩余长度都是 5，同步走：`4≠6` → `1≠1`? 不，A 走到 `1`、B 走到 `1`（这里两个 `1` 是不同节点，值相同但引用不同）继续 → `8` 和 `8` 是同一个节点，命中交点。

这里体现了一个关键点：比较的是**节点引用**而不是节点的 `val`，所以「值相同但引用不同」的两个 `1` 不会被误判为交点。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(m + n) — 各遍历一次统计长度 + 一次同步遍历找交点 |
| 空间 | O(1) — 只用几个指针，无额外存储 |

---

## 代码实现

### 思路

1. 空链表直接返回 `null`（防御性处理）；
2. 用临时指针 `node` 分别遍历 `headA`、`headB` 统计长度 `headALength`、`headBLength`；
3. 用两个新指针 `nodeA`、`nodeB` 重新指向表头，让较长的一方先走差值步；
4. `nodeA`、`nodeB` 同步走，`==` 判断引用是否相同，相同即返回；
5. 走到末尾都不同，返回 `null`。

### 代码

```java
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
    if (headA == null || headB == null) {
        return null;
    }

    // 1. 分别统计两条链表的长度
    int headALength = 0;
    ListNode node = headA;
    while (node != null) {
        headALength++;
        node = node.next;
    }

    int headBLength = 0;
    node = headB;
    while (node != null) {
        headBLength++;
        node = node.next;
    }

    // 2. 让较长的链表先走 |headALength - headBLength| 步，把两条链表的剩余长度对齐
    ListNode nodeA = headA;
    ListNode nodeB = headB;
    while (headALength > headBLength) {
        nodeA = nodeA.next;
        headALength--;
    }
    while (headALength < headBLength) {
        nodeB = nodeB.next;
        headBLength--;
    }

    // 3. 同步向后走，第一个相同的节点就是交点
    while (nodeA != null && nodeB != null) {
        if (nodeA == nodeB) {
            return nodeA;
        }
        nodeA = nodeA.next;
        nodeB = nodeB.next;
    }

    return null;
}
```

### 复杂度

- **时间 O(m + n)**：统计长度各走一遍，找交点再走一遍，线性。
- **空间 O(1)**：只用了 `node`、`nodeA`、`nodeB` 几个指针。

---

## 关键点

1. **为什么先走长度差**：相交之后两条链表的节点完全共享，所以「交点到末尾」的长度相同。长链表在交点之前多出来的那段不可能是交点，先让长链表走掉差值，剩下的长度就一样了，之后同步走，第一个相同节点必然是交点。

2. **必须用 `==` 比较引用，不能用 `val`**：题目要求返回「相交的起始节点」，指的是**同一个节点对象**，而不是「值相等的节点」。两条链表可能各自含有值相同但引用不同的节点（例如示例 1 里两个 `1`），用 `==` 比较引用才能正确区分；用 `val` 或 `equals` 会误判。

3. **统计长度用临时指针，不破坏原链表**：统计阶段用 `node` 走一遍、找交点阶段用 `nodeA`/`nodeB` 重新从表头走，全程不修改任何节点的 `next`，满足题目「返回后链表必须保持原始结构」的要求。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#141](https://leetcode.cn/problems/linked-list-cycle/) | 环形链表 | 同为链表指针技巧，用快慢指针判断是否有环，而非长度差对齐 |
| [#142](https://leetcode.cn/problems/linked-list-cycle-ii/) | 环形链表 II | 快慢指针 + 二次相遇找环入口，是「找重合节点」的进阶变体 |
| [#21](https://leetcode.cn/problems/merge-two-sorted-lists/) | 合并两个有序链表 | 双指针同步遍历两条链表，但比较的是 `val` 决定谁先走，而非找引用交点 |
