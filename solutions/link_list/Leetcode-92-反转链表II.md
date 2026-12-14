# LeetCode 92 - Reverse Linked List II（反转链表 II）

| 项目 | 内容 |
|------|------|
| 难度 | Medium |
| 链接 | [反转链表 II](https://leetcode.cn/problems/reverse-linked-list-ii/) |
| 类别 | 链表 · 头插法 |

---

## 题目描述

给你单链表的头指针 `head` 和两个整数 `left` 和 `right`（`left <= right`），请你反转从位置 `left` 到位置 `right` 的链表节点，返回反转后的链表。**进阶**：使用一趟扫描完成反转。

### 示例

```
输入：head = [1,2,3,4,5], left = 2, right = 4
输出：[1,4,3,2,5]
```

```
输入：head = [5], left = 1, right = 1
输出：[5]
```

### 约束

- 链表中节点数目为 `n`
- `1 <= n <= 500`
- `-500 <= Node.val <= 500`
- `1 <= left <= right <= n`

---

## 解题思路

### 核心思想：哑结点定位 + 区间头插法

两个关键点：

1. **哑结点 dummy**：`left == 1` 时头结点本身要参与反转，没有 dummy 就要特判 prev 的取值；加上 dummy 后统一处理。
2. **头插法**：先让 `prev` 走到第 `left - 1` 个节点（反转区间的**前驱**），`cur = prev.next` 是区间第一个节点。每轮循环把 `cur.next` 摘下来插到 `prev` 之后：

```
prev → cur → next → ...        （初始）
操作：cur.next = next.next;    （cur 跨过 next 连到 next 后面）
      next.next = prev.next;   （next 插到 prev 之后、区间最前）
      prev.next = next;
每轮固定 cur 不动，新元素一个个「顶」到区间头部，right-left 轮后区间反转完毕。
```

走查 `1 → 2 → 3 → 4 → 5, left=2, right=4`：

```
dummy→1→[2→3→4]→5，prev=1，cur=2
第 1 轮：摘 3 插到 1 后 → 1→3→2→4→5
第 2 轮：摘 4 插到 1 后 → 1→4→3→2→5
返回 dummy.next = 1→4→3→2→5 ✓
```

### 复杂度分析

| 维度 | 复杂度 |
|------|--------|
| 时间 | O(n) — 定位 prev 走 left-1 步，头插 right-left 轮，一趟完成 |
| 空间 | O(1) — 只用常数个指针 |

---

## 代码实现

### 思路

1. 建 `dummy`，`prev` 从 dummy 走 `left - 1` 步到达区间前驱；
2. `cur = prev.next`，循环 `right - left` 次，每轮摘 `cur.next` 头插到 `prev` 之后；
3. 返回 `dummy.next`。

### 代码

```java
public ListNode reverseBetween(ListNode head, int left, int right) {
    ListNode dummy = new ListNode(0, head);
    ListNode prev = dummy;
    for (int i = 0; i < left - 1; i++) {
        prev = prev.next;
    }

    // cur 是区间第一个节点，反转后成为区间尾
    ListNode cur = prev.next;
    for (int i = 0; i < right - left; i++) {
        ListNode next = cur.next;
        cur.next = next.next;
        next.next = prev.next;
        prev.next = next;
    }

    return dummy.next;
}
```

---

## 关键点

1. **哑结点统一边界**：`left = 1` 时区间前驱不存在，dummy 让 prev 恒有落点，是链表题处理「头可能变」的标准手段。

2. **头插法与整体反转法对比**：另一做法是「切断区间 → 整段反转（#206 模板）→ 接回前后」，需要 4 个指针变量、三段拼接；头插法一趟扫描、循环体固定三行，更简洁但下标关系更精巧。

3. **`next.next = prev.next` 而非 `next.next = cur`**：插入位置是 prev 的下一个（区间当前最前），而不是 cur——第一轮两者相同，之后 `prev.next` 一直在变，写错就成环。

4. **`cur` 在整个循环中不动**：它最终是反转后的区间尾，其 `next` 由最后一轮的 `cur.next = next.next` 定格为区间的后继节点，无需再处理。

5. **left == right 天然正确**：`right - left = 0`，头插循环不执行，直接返回原链表；`n = 1` 同理。
