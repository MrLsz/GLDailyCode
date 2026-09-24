# LeetCode 19 - Remove Nth Node From End of List（删除链表的倒数第 N 个结点）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [删除链表的倒数第 N 个结点](https://leetcode.cn/problems/remove-nth-node-from-end-of-list/) |
| 类别 | 链表 · 双指针 |
| 关联题目 | #206 反转链表、#160 相交链表、#21 合并两个有序链表 |

---

## 题目描述

给你一个链表，删除链表的倒数第 `n` 个结点，并且返回链表的头结点。

### 示例

```
输入：head = [1,2,3,4,5], n = 2
输出：[1,2,3,5]
```

```
输入：head = [1], n = 1
输出：[]
```

```
输入：head = [1,2], n = 1
输出：[1]
```

### 约束

- 链表中结点的数目为 `sz`
- `1 <= sz <= 30`
- `0 <= Node.val <= 100`
- `1 <= n <= sz`

---

## 解题思路

### 核心思想：虚拟头节点 + 两次遍历，把「倒数第 n 个」转成「正数第 length - n + 1 个」

删除链表节点必须拿到它的**前驱**，再让 `前驱.next = 前驱.next.next`。问题是倒数第 n 个结点，正着数是第 `length - n + 1` 个，它的前驱就是第 `length - n` 个。所以只要知道链表长度 `length`，就能定位前驱。

但有个坑：当 `n == length`（要删的是头节点）时，头节点没有前驱，直接用「走 `length - n` 步到前驱」会落空。解法是用一个**虚拟头节点 `dummyHead`** 指向真正的头节点，把「删头节点」也统一成「删 `dummyHead` 后面的节点」。

于是整个过程拆成两步：

1. 第一遍遍历统计长度 `length`；
2. 第二遍从 `dummyHead` 出发，走 `length - n` 步，停在待删节点的前驱，执行 `node.next = node.next.next`。

以 `head = [1,2,3,4,5], n = 2` 为例：

- `length = 5`，待删的是倒数第 2 个即正数第 4 个（值 4），前驱是第 3 个（值 3）；
- 从 `dummyHead` 走 `5 - 2 = 3` 步：`dummyHead → 1 → 2 → 3`，停在值 3 的节点；
- `3.next = 3.next.next`，即把值 4 的节点跳过，链表变成 `[1,2,3,5]`。

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 两趟遍历各 O(n)，总体线性 |
| 空间 | O(1) — 只用 `dummyHead` 和几个指针，无额外存储 |

---

## 代码实现

### 思路

1. 创建虚拟头节点 `dummyHead`，令 `dummyHead.next = head`；
2. 第一遍用 `node` 从 `head` 出发统计长度 `length`；
3. 第二遍让 `node` 从 `dummyHead` 出发，走 `length - n` 步到待删节点的前驱；
4. 执行 `node.next = node.next.next` 跳过待删节点；
5. 返回 `dummyHead.next`（若删的是头节点，这里返回的正是新头）。

### 代码

```java
public ListNode removeNthFromEnd(ListNode head, int n) {
    // 虚拟头节点：统一处理「删除头节点」的情况（倒数第 length 个）
    ListNode dummyHead = new ListNode();
    dummyHead.next = head;

    // 第一遍：统计链表长度
    int length = 0;
    ListNode node = head;
    while (node != null) {
        length++;
        node = node.next;
    }

    // 第二遍：从虚拟头出发，走 length - n 步到「待删除节点的前驱」
    node = dummyHead;
    int steps = length - n;
    while (steps > 0) {
        node = node.next;
        steps--;
    }

    // 跳过待删除节点
    node.next = node.next.next;

    return dummyHead.next;
}
```

### 复杂度

- **时间 O(n)**：统计长度 + 定位前驱，各走一遍，线性。
- **空间 O(1)**：只用了 `dummyHead` 与一个指针 `node`。

---

## 关键点

1. **为什么要虚拟头节点**：当 `n == length`（删头节点）时，真正的头节点没有前驱，直接操作会特判。引入 `dummyHead` 后，头节点也变成「`dummyHead` 后面的普通节点」，删除逻辑统一成一句 `node.next = node.next.next`，无需分支。

2. **为什么从 `dummyHead` 走 `length - n` 步正好到前驱**：待删节点是倒数第 n 个，即正数第 `length - n + 1` 个；它的前驱是第 `length - n` 个。把 `dummyHead` 当作「第 0 个」，往前走 `length - n` 步，恰好落在第 `length - n` 个（前驱）上，而非待删节点本身。

3. **返回 `dummyHead.next` 而不是 `head`**：删头节点时 `head` 已经不在链表里了，但 `dummyHead.next` 始终指向新的真正头节点，所以统一返回 `dummyHead.next` 最安全。这个细节是删头节点用例能通过的关键。

---

## 关联题目

| 题号 | 题目 | 变化点 |
|------|------|--------|
| [#206](https://leetcode.cn/problems/reverse-linked-list/) | 反转链表 | 同为链表指针操作，但本题是「定位 + 跳过」，反转则是逐节点翻转 `next` 指向 |
| [#160](https://leetcode.cn/problems/intersection-of-two-linked-lists/) | 相交链表 | 同为链表双指针，但本题靠「长度差定位」，相交链表靠「剩余长度对齐找交点」 |
| [#21](https://leetcode.cn/problems/merge-two-sorted-lists/) | 合并两个有序链表 | 同为链表指针操作 + 虚拟头节点技巧，但本题只删一个节点，合并是双链表归并 |
